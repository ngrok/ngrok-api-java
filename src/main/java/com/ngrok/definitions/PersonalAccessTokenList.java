/* Code generated for API Clients. DO NOT EDIT. */

package com.ngrok.definitions;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
import java.util.Optional;

/**
 * A class encapsulating the {@link PersonalAccessTokenList} resource.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class PersonalAccessTokenList implements Pageable {
    @JsonProperty("tokens")
    @JsonInclude(value = JsonInclude.Include.NON_ABSENT)
    private final java.util.List<PersonalAccessToken> tokens;
    @JsonProperty("uri")
    @JsonInclude(value = JsonInclude.Include.NON_ABSENT)
    private final java.net.URI uri;
    @JsonProperty("next_page_uri")
    @JsonInclude(value = JsonInclude.Include.NON_ABSENT)
    private final Optional<java.net.URI> nextPageUri;

    /**
     * Creates a new instance of {@link PersonalAccessTokenList}.
     *
     * @param tokens list of access tokens visible to the authenticated account
     * @param uri URI of the access token API resource list
     * @param nextPageUri URI for the next page of results, or null if there are no more pages.
     */
    @JsonCreator
    public PersonalAccessTokenList(
        @JsonProperty("tokens") final java.util.List<PersonalAccessToken> tokens,
        @JsonProperty("uri") final java.net.URI uri,
        @JsonProperty("next_page_uri") final Optional<java.net.URI> nextPageUri
    ) {
        this.tokens = tokens != null ? tokens : java.util.Collections.emptyList();
        this.uri = Objects.requireNonNull(uri, "uri is required");
        this.nextPageUri = nextPageUri != null ? nextPageUri : Optional.empty();
    }

    /**
     * list of access tokens visible to the authenticated account
     *
     * @return the value of the property as a {@link java.util.List} of {@link PersonalAccessToken}
     */
    public java.util.List<PersonalAccessToken> getTokens() {
        return this.tokens;
    }

    /**
     * URI of the access token API resource list
     *
     * @return the value of the property as a {@link java.net.URI}
     */
    public java.net.URI getUri() {
        return this.uri;
    }

    /**
     * URI for the next page of results, or null if there are no more pages.
     *
     * @return the value of the property as a {@link java.net.URI} wrapped in an {@link Optional}
     */
    public Optional<java.net.URI> getNextPageUri() {
        return this.nextPageUri;
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        
        final PersonalAccessTokenList other = (PersonalAccessTokenList) o;
        return
            this.tokens.equals(other.tokens)&&
            this.uri.equals(other.uri)&&
            this.nextPageUri.equals(other.nextPageUri);
        
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            this.tokens,
            this.uri,
            this.nextPageUri
        );
    }

    @Override
    public String toString() {
        return "PersonalAccessTokenList{" +
            "tokens='" + this.tokens +
            "', uri='" + this.uri +
            "', nextPageUri='" + this.nextPageUri.map(Object::toString).orElse("(null)") +
            "'}";
    }
}
