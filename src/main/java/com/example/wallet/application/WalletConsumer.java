package com.example.wallet.application;

import akka.javasdk.annotations.ComponentId;
import akka.javasdk.annotations.Consume;
import akka.javasdk.annotations.Produce;
import akka.javasdk.consumer.Consumer;
import com.example.wallet.domain.WalletEvent;

@ComponentId("wallet-consumer")
@Consume.FromEventSourcedEntity(WalletEntity.class)
@Produce.ToTopic("wallet-topic")
public class WalletConsumer extends Consumer {

  public Effect onEvent(WalletEvent event) {
    return effects().produce(event);
  }
}
