package fr.mma.df.codinggame.api.feature.message

import fr.mma.df.codinggame.api.feature.offre.OffreDto
import fr.mma.df.codinggame.api.feature.purchase.PurchaseDto
import fr.mma.df.codinggame.api.feature.resourceTheft.ResourceTheft
import fr.mma.df.codinggame.api.feature.resourceTheft.TheftMessage
import org.slf4j.LoggerFactory
import org.springframework.amqp.core.FanoutExchange
import org.springframework.amqp.core.MessagePostProcessor
import org.springframework.amqp.core.MessageProperties
import org.springframework.amqp.rabbit.core.RabbitAdmin
import org.springframework.amqp.rabbit.core.RabbitTemplate
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
import org.springframework.web.client.RestTemplate

@Service
class MessageService(
    @Autowired(required = false) private val rabbitTemplate: RabbitTemplate?,
    @Autowired(required = false) private val rabbitAdmin: RabbitAdmin?,
    @Autowired(required = false) private val fanoutExchange: FanoutExchange?,
    @Autowired(required = false) private val restTemplate: RestTemplate?,
    @Value("\${spring.rabbitmq.host:localhost}") private val rabbitHost: String,
    @Value("\${spring.rabbitmq.username:guest}") private val rabbitAdminUsername: String,
    @Value("\${spring.rabbitmq.password:guest}") private val rabbitAdminPassword: String,
) {
    @Value("\${exchange.main.name:test}")
    private val mainExchangeName: String = ""

    private val logger = LoggerFactory.getLogger(MessageService::class.java)

    fun sendMessageToExchange(message: Message) {
        if (rabbitTemplate == null) { logger.debug("RabbitMQ désactivé – ignoré: $message"); return }
        try { rabbitTemplate.convertAndSend(mainExchangeName, "", message, enrichMessage(message)) }
        catch (e: Exception) { logger.error("Erreur broker: $message", e) }
    }

    fun sendMessageToQueue(userUUID: String, message: Message) {
        if (rabbitTemplate == null) { logger.debug("RabbitMQ désactivé – ignoré pour $userUUID"); return }
        try { rabbitTemplate.convertAndSend("user.${userUUID}", message, enrichMessage(message)) }
        catch (e: Exception) { logger.error("Erreur broker pour $userUUID", e) }
    }

    fun publishOfferMessage(offre: OffreDto) = sendMessageToExchange(Message(type = MessageType.OFFRE, message = offre))
    fun publishRemoveOfferMessage(offre: OffreDto) = sendMessageToExchange(Message(type = MessageType.OFFRE_SUPPRIMEE, message = offre))
    fun publishPurchaseMessage(purchase: PurchaseDto) = sendMessageToExchange(Message(type = MessageType.ACHAT, message = purchase))

    fun publishTheftMessage(theft: ResourceTheft) {
        val message = Message(type = MessageType.VOL, message = TheftMessage(
            victimName = theft.victim?.name, attackerName = theft.attacker?.name,
            ressourceType = theft.resourceType, amountStolen = theft.amountStolen,
            moneySpent = theft.moneySpent, status = theft.status
        ))
        theft.victim?.id?.let { sendMessageToQueue(it, message) }
        theft.attacker?.id?.let { sendMessageToQueue(it, message) }
    }

    fun <T : Any> publishMessage(messageType: MessageType, content: T) = sendMessageToExchange(Message(type = messageType, message = content))
    fun <T : Any> publishMessage(playerId: String, messageType: MessageType, content: T) = sendMessageToQueue(playerId, Message(type = messageType, message = content))

    fun setupRabbitMQUser(playerName: String, playerId: String) {
        if (rabbitAdmin == null) { logger.debug("RabbitMQ désactivé – setupRabbitMQUser ignoré"); return }
    }
}

fun enrichMessage(message: Message): MessagePostProcessor =
    MessagePostProcessor { msg ->
        msg.messageProperties.apply {
            expiration = getExpirationMessage(messageType = message.type)
            contentType = MessageProperties.CONTENT_TYPE_JSON
            headers["eventType"] = message.type.name
            headers["source"] = "api"
            headers["publishedAt"] = System.currentTimeMillis()
        }
        msg
    }

fun getExpirationMessage(messageType: MessageType) = when (messageType) {
    MessageType.ACHAT, MessageType.OFFRE_SUPPRIMEE, MessageType.RISQUE_APPARU, MessageType.OFFRE -> "300000"
    else -> "60000"
}