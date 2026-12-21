/* Code generated for API Clients. DO NOT EDIT. */

package com.ngrok.services;

import com.github.tomakehurst.wiremock.core.WireMockConfiguration;
import com.ngrok.DefaultNgrokApiClient;
import com.ngrok.Ngrok;
import com.ngrok.TestBase;
import de.mkammerer.wiremock.WireMockExtension;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

import java.time.OffsetDateTime;
import java.util.Collections;

import static com.github.tomakehurst.wiremock.client.WireMock.*;

public class PersonalAccessTokensTest {
    private static final String TOKEN = "{\"id\":\"pat_test\",\"uri\":\"/access_tokens/pat_test\",\"created_at\":\"2026-01-01T00:00:00Z\"}";

    @RegisterExtension
    final WireMockExtension wireMock = new WireMockExtension(new WireMockConfiguration().dynamicPort());

    private PersonalAccessTokens tokens() {
        return new Ngrok(DefaultNgrokApiClient.newBuilder(TestBase.FAKE_API_SECRET)
            .baseUri(wireMock.getBaseUri()).build()).personalAccessTokens();
    }

    @Test
    public void createSendsRfc3339ExpirationAndOmitsUnsetLists() throws InterruptedException {
        wireMock.stubFor(post(urlEqualTo("/access_tokens"))
            .withRequestBody(equalToJson("{\"expires_at\":\"2030-01-01T00:00:00Z\"}"))
            .willReturn(okJson(TOKEN)));

        tokens().create().expiresAt(OffsetDateTime.parse("2030-01-01T00:00:00Z")).blockingCall();
    }

    @Test
    public void clearAclSendsEmptyListAndOmitsScopes() throws InterruptedException {
        wireMock.stubFor(patch(urlEqualTo("/access_tokens/pat_test"))
            .withRequestBody(equalToJson("{\"acl\":[]}"))
            .willReturn(okJson(TOKEN)));

        tokens().update("pat_test").acl(Collections.emptyList()).blockingCall();
    }
}
