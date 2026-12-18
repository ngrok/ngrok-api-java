/* Code generated for API Clients. DO NOT EDIT. */

package com.ngrok.definitions;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;
import java.util.Optional;

/**
 * A class encapsulating the {@link PersonalAccessToken} resource.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class PersonalAccessToken {
    @JsonProperty("id")
    @JsonInclude(value = JsonInclude.Include.NON_ABSENT)
    private final String id;
    @JsonProperty("uri")
    @JsonInclude(value = JsonInclude.Include.NON_ABSENT)
    private final java.net.URI uri;
    @JsonProperty("description")
    @JsonInclude(value = JsonInclude.Include.NON_ABSENT)
    private final Optional<String> description;
    @JsonProperty("token")
    @JsonInclude(value = JsonInclude.Include.NON_ABSENT)
    private final Optional<String> token;
    @JsonProperty("created_at")
    @JsonInclude(value = JsonInclude.Include.NON_ABSENT)
    private final java.time.OffsetDateTime createdAt;
    @JsonProperty("expires_at")
    @JsonInclude(value = JsonInclude.Include.NON_ABSENT)
    private final Optional<java.time.OffsetDateTime> expiresAt;
    @JsonProperty("revoked_at")
    @JsonInclude(value = JsonInclude.Include.NON_ABSENT)
    private final Optional<java.time.OffsetDateTime> revokedAt;
    @JsonProperty("scopes")
    @JsonInclude(value = JsonInclude.Include.NON_ABSENT)
    private final java.util.List<String> scopes;
    @JsonProperty("acl")
    @JsonInclude(value = JsonInclude.Include.NON_ABSENT)
    private final java.util.List<String> acl;

    /**
     * Creates a new instance of {@link PersonalAccessToken}.
     *
     * @param id unique identifier of the access token
     * @param uri URI of this access token API resource
     * @param description human-readable description of this token
     * @param token opaque bearer token secret. <strong>Only present in the Create response.</strong>
     * @param createdAt timestamp when the token was created, RFC 3339 format
     * @param expiresAt optional expiration time, RFC 3339 format. Omitted if the token does not expire.
     * @param revokedAt optional timestamp when the token was revoked, RFC 3339 format. Omitted if not revoked.
     * @param scopes scopes this token was granted. Effective access is also limited by the owner&#39;s current role.
     * @param acl rules that limit what this token can reach. Empty if the token has no acl.
     */
    @JsonCreator
    public PersonalAccessToken(
        @JsonProperty("id") final String id,
        @JsonProperty("uri") final java.net.URI uri,
        @JsonProperty("description") final Optional<String> description,
        @JsonProperty("token") final Optional<String> token,
        @JsonProperty("created_at") final java.time.OffsetDateTime createdAt,
        @JsonProperty("expires_at") final Optional<java.time.OffsetDateTime> expiresAt,
        @JsonProperty("revoked_at") final Optional<java.time.OffsetDateTime> revokedAt,
        @JsonProperty("scopes") final java.util.List<String> scopes,
        @JsonProperty("acl") final java.util.List<String> acl
    ) {
        this.id = Objects.requireNonNull(id, "id is required");
        this.uri = Objects.requireNonNull(uri, "uri is required");
        this.description = description != null ? description : Optional.empty();
        this.token = token != null ? token : Optional.empty();
        this.createdAt = Objects.requireNonNull(createdAt, "createdAt is required");
        this.expiresAt = expiresAt != null ? expiresAt : Optional.empty();
        this.revokedAt = revokedAt != null ? revokedAt : Optional.empty();
        this.scopes = scopes != null ? scopes : java.util.Collections.emptyList();
        this.acl = acl != null ? acl : java.util.Collections.emptyList();
    }

    /**
     * unique identifier of the access token
     *
     * @return the value of the property as a {@link String}
     */
    public String getId() {
        return this.id;
    }

    /**
     * URI of this access token API resource
     *
     * @return the value of the property as a {@link java.net.URI}
     */
    public java.net.URI getUri() {
        return this.uri;
    }

    /**
     * human-readable description of this token
     *
     * @return the value of the property as a {@link String} wrapped in an {@link Optional}
     */
    public Optional<String> getDescription() {
        return this.description;
    }

    /**
     * opaque bearer token secret. <strong>Only present in the Create
     * response.</strong>
     *
     * @return the value of the property as a {@link String} wrapped in an {@link Optional}
     */
    public Optional<String> getToken() {
        return this.token;
    }

    /**
     * timestamp when the token was created, RFC 3339 format
     *
     * @return the value of the property as a {@link java.time.OffsetDateTime}
     */
    public java.time.OffsetDateTime getCreatedAt() {
        return this.createdAt;
    }

    /**
     * optional expiration time, RFC 3339 format. Omitted if the token does not expire.
     *
     * @return the value of the property as a {@link java.time.OffsetDateTime} wrapped in an {@link Optional}
     */
    public Optional<java.time.OffsetDateTime> getExpiresAt() {
        return this.expiresAt;
    }

    /**
     * optional timestamp when the token was revoked, RFC 3339 format. Omitted if not
     * revoked.
     *
     * @return the value of the property as a {@link java.time.OffsetDateTime} wrapped in an {@link Optional}
     */
    public Optional<java.time.OffsetDateTime> getRevokedAt() {
        return this.revokedAt;
    }

    /**
     * scopes this token was granted. Effective access is also limited by the
     * owner&#39;s current role.
     *
     * @return the value of the property as a {@link java.util.List} of {@link String}
     */
    public java.util.List<String> getScopes() {
        return this.scopes;
    }

    /**
     * rules that limit what this token can reach. Empty if the token has no acl.
     *
     * @return the value of the property as a {@link java.util.List} of {@link String}
     */
    public java.util.List<String> getAcl() {
        return this.acl;
    }

    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        
        final PersonalAccessToken other = (PersonalAccessToken) o;
        return
            this.id.equals(other.id)&&
            this.uri.equals(other.uri)&&
            this.description.equals(other.description)&&
            this.token.equals(other.token)&&
            this.createdAt.equals(other.createdAt)&&
            this.expiresAt.equals(other.expiresAt)&&
            this.revokedAt.equals(other.revokedAt)&&
            this.scopes.equals(other.scopes)&&
            this.acl.equals(other.acl);
        
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            this.id,
            this.uri,
            this.description,
            this.token,
            this.createdAt,
            this.expiresAt,
            this.revokedAt,
            this.scopes,
            this.acl
        );
    }

    @Override
    public String toString() {
        return "PersonalAccessToken{" +
            "id='" + this.id +
            "', uri='" + this.uri +
            "', description='" + this.description.orElse("(null)") +
            "', token='" + this.token.orElse("(null)") +
            "', createdAt='" + this.createdAt +
            "', expiresAt='" + this.expiresAt.map(Object::toString).orElse("(null)") +
            "', revokedAt='" + this.revokedAt.map(Object::toString).orElse("(null)") +
            "', scopes='" + this.scopes +
            "', acl='" + this.acl +
            "'}";
    }
}
