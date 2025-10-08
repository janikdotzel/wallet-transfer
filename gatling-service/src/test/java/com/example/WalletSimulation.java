
package com.example;

import io.gatling.javaapi.core.*;
import io.gatling.javaapi.http.*;

import java.util.UUID;

import static io.gatling.javaapi.core.CoreDsl.*;
import static io.gatling.javaapi.http.HttpDsl.*;

public class WalletSimulation extends Simulation {

  HttpProtocolBuilder httpProtocol = http
    .baseUrl("http://localhost:9000")
    .acceptHeader("text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8")
    .doNotTrackHeader("1")
    .acceptLanguageHeader("en-US,en;q=0.5")
    .acceptEncodingHeader("gzip, deflate")
    .userAgentHeader("Mozilla/5.0 (Windows NT 5.1; rv:31.0) Gecko/20100101 Firefox/31.0");

  ScenarioBuilder scn = scenario("WalletSimulation")
    .exec(session -> session.set("id", UUID.randomUUID().toString()))
    .exec(
      http("create_wallet")
        .post(session -> "/wallet/" + session.getString("id") + "/create/100")
    )
    .pause(1)
    .exec(
      http("get_wallet")
        .get(session -> "/wallet/" + session.getString("id"))
    );

  {
    setUp(
      scn.injectOpen(constantUsersPerSec(10).during(java.time.Duration.ofMinutes(2)))
    ).protocols(httpProtocol);
  }
}
