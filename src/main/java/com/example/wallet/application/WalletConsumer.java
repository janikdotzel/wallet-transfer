package com.example.wallet.application;

import akka.javasdk.annotations.ComponentId;
import akka.javasdk.annotations.Consume;
import akka.javasdk.annotations.Produce;
import akka.javasdk.consumer.Consumer;
import com.example.wallet.domain.WalletEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


@ComponentId("wallet-consumer")
@Consume.FromEventSourcedEntity(WalletEntity.class)
@Produce.ToTopic("wallet-topic")
public class WalletConsumer extends Consumer {

    private static final Logger logger = LoggerFactory.getLogger(WalletConsumer.class);

    public Effect onEvent(WalletEvent event) {
        logger.info("Consumed WalletEvent: {}", event);
        return effects().produce(event);
    }
}
