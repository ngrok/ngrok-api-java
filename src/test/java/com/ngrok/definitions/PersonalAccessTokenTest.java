/* Code generated for API Clients. DO NOT EDIT. */

package com.ngrok.definitions;

import org.junit.jupiter.api.Test;

import java.net.URI;
import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class PersonalAccessTokenTest {
    @Test
    public void toStringOmitsTokenSecret() {
        final PersonalAccessToken token = new PersonalAccessToken(
            "pat_example", URI.create("/access_tokens/pat_example"), Optional.empty(),
            Optional.of("test-secret"), OffsetDateTime.parse("2021-06-08T21:09:00Z"),
            Optional.empty(), Optional.empty(), Collections.emptyList(), Collections.emptyList()
        );

        assertEquals(Optional.of("test-secret"), token.getToken());
        assertTrue(token.toString().contains(token.getId()));
        assertFalse(token.toString().contains("test-secret"));
    }
}
