package com.example.transfer.application;

import akka.javasdk.annotations.ComponentId;
import akka.javasdk.annotations.Consume;
import akka.javasdk.annotations.DeleteHandler;
import akka.javasdk.annotations.Produce;
import akka.javasdk.consumer.Consumer;
import com.example.transfer.domain.TransferState;
import com.example.wallet.domain.WalletEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@ComponentId("transfer-consumer")
@Consume.FromWorkflow(TransferWorkflow.class)
@Produce.ToTopic("wallet-topic")
public class TransferConsumer extends Consumer {

    private static final Logger logger = LoggerFactory.getLogger(TransferConsumer.class);

    public Effect onUpdate(TransferState transferState) {
        logger.info("Consumed TransferState: {}", transferState);
        return effects().produce(transferState);
    }

    @DeleteHandler
    public Effect onDelete() {
        return effects().done();
    }
}