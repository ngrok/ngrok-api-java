/* Code generated for API Clients. DO NOT EDIT. */

package com.ngrok.services;

import com.ngrok.NgrokApiClient;
import com.ngrok.definitions.*;

import java.util.AbstractMap;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.CompletionStage;
import java.util.concurrent.ExecutionException;
import java.util.function.Function;
import java.util.stream.Stream;

/**
 * Access tokens are scoped bearer credentials for the ngrok agent, the ngrok
 *  API, and the ngrok MCP server. A token acts as its owner, a user or a
 *  service user, and can use only its scopes, and only while the owner&#39;s
 *  current role still grants them. The token value is returned only when it
 *  is created; store it securely.
 *
 * See also <a href="https://ngrok.com/docs/api-reference/personalaccesstokens">https://ngrok.com/docs/api-reference/personalaccesstokens</a>.
 */
public class PersonalAccessTokens {
    private final NgrokApiClient apiClient;

    /**
     * Creates a new sub-client for PersonalAccessTokens.
     *
     * @param apiClient an instance of {@link com.ngrok.NgrokApiClient}
     */
    public PersonalAccessTokens(final NgrokApiClient apiClient) {
        this.apiClient = Objects.requireNonNull(apiClient, "apiClient is required");
    }
    
    /**
     * A builder object encapsulating state for an unsent Create API call.
     */
    public class CreateCallBuilder {
        private Optional<String> description = Optional.empty();
        private Optional<java.time.OffsetDateTime> expiresAt = Optional.empty();
        private Optional<java.util.List<String>> scopes = Optional.empty();
        private Optional<java.util.List<String>> acl = Optional.empty();

        private CreateCallBuilder(
        ) {
        }
        
        /**
         * human-readable description of this token. Optional, max 255 bytes.
         *
         * @param description the value of the description parameter as a {@link String}
         * @return the call builder instance
         */
        public CreateCallBuilder description(final String description) {
            this.description = Optional.of(Objects.requireNonNull(description, "description is required"));
            return this;
        }

        /**
         * human-readable description of this token. Optional, max 255 bytes.
         *
         * @param description the value of the description parameter as an {@link Optional} of {@link String}
         * @return the call builder instance
         */
        public CreateCallBuilder description(final Optional<String> description) {
            this.description = Objects.requireNonNull(description, "description is required");
            return this;
        }
        
        /**
         * optional expiration time for this token. If unset the token does not expire.
         *
         * @param expiresAt the value of the expires_at parameter as a {@link java.time.OffsetDateTime}
         * @return the call builder instance
         */
        public CreateCallBuilder expiresAt(final java.time.OffsetDateTime expiresAt) {
            this.expiresAt = Optional.of(Objects.requireNonNull(expiresAt, "expiresAt is required"));
            return this;
        }

        /**
         * optional expiration time for this token. If unset the token does not expire.
         *
         * @param expiresAt the value of the expires_at parameter as an {@link Optional} of {@link java.time.OffsetDateTime}
         * @return the call builder instance
         */
        public CreateCallBuilder expiresAt(final Optional<java.time.OffsetDateTime> expiresAt) {
            this.expiresAt = Objects.requireNonNull(expiresAt, "expiresAt is required");
            return this;
        }
        
        /**
         * scopes this token can use, for example <code>[&#34;endpoints:read&#34;]</code>.
         * Each must be a scope you can grant.
         *
         * @param scopes the value of the scopes parameter as a {@link java.util.List} of {@link String}
         * @return the call builder instance
         */
        public CreateCallBuilder scopes(final java.util.List<String> scopes) {
            this.scopes = Optional.of(Objects.requireNonNull(scopes, "scopes is required"));
            return this;
        }

        /**
         * scopes this token can use, for example <code>[&#34;endpoints:read&#34;]</code>.
         * Each must be a scope you can grant.
         *
         * @param scopes the value of the scopes parameter as an {@link Optional} of {@link java.util.List} of {@link String}
         * @return the call builder instance
         */
        public CreateCallBuilder scopes(final Optional<java.util.List<String>> scopes) {
            this.scopes = Objects.requireNonNull(scopes, "scopes is required");
            return this;
        }
        
        /**
         * optional rules that limit what this token can reach. <code>bind:</code> rules
         * limit the endpoints its agent can start. <code>connect:</code> rules limit the
         * private endpoints it can dial, for example
         * <code>connect:*.staging.internal</code>. <code>traffic_policy:deny</code> stops
         * its agent from setting a Traffic Policy. The acl doesn&#39;t limit the API calls
         * the token&#39;s scopes allow.
         *
         * @param acl the value of the acl parameter as a {@link java.util.List} of {@link String}
         * @return the call builder instance
         */
        public CreateCallBuilder acl(final java.util.List<String> acl) {
            this.acl = Optional.of(Objects.requireNonNull(acl, "acl is required"));
            return this;
        }

        /**
         * optional rules that limit what this token can reach. <code>bind:</code> rules
         * limit the endpoints its agent can start. <code>connect:</code> rules limit the
         * private endpoints it can dial, for example
         * <code>connect:*.staging.internal</code>. <code>traffic_policy:deny</code> stops
         * its agent from setting a Traffic Policy. The acl doesn&#39;t limit the API calls
         * the token&#39;s scopes allow.
         *
         * @param acl the value of the acl parameter as an {@link Optional} of {@link java.util.List} of {@link String}
         * @return the call builder instance
         */
        public CreateCallBuilder acl(final Optional<java.util.List<String>> acl) {
            this.acl = Objects.requireNonNull(acl, "acl is required");
            return this;
        }
        
        /**
         * Initiates the API call asynchronously.
         *
         * @return a {@link CompletionStage} of {@link PersonalAccessToken}
         */
        public CompletionStage<PersonalAccessToken> call() {
            return apiClient.sendRequest(
                NgrokApiClient.HttpMethod.POST,
                "/access_tokens",
                Stream.empty(),
                Stream.of(
                    new AbstractMap.SimpleEntry<>("description", this.description.map(Function.identity())),
                    new AbstractMap.SimpleEntry<>("expires_at", this.expiresAt.map(Function.identity())),
                    new AbstractMap.SimpleEntry<>("scopes", Optional.of(this.scopes).filter(scopes -> !scopes.isEmpty()).map(Function.identity())),
                    new AbstractMap.SimpleEntry<>("acl", Optional.of(this.acl).filter(acl -> !acl.isEmpty()).map(Function.identity()))
                ),
                Optional.of(PersonalAccessToken.class)
            );
        }

        /**
         * Initiates the API call and blocks until it returns.
         *
         * @return {@link PersonalAccessToken}
         * @throws InterruptedException if the thread was interrupted during the call
         */
        public PersonalAccessToken blockingCall() throws InterruptedException {
            try {
                return call().toCompletableFuture().get();
            } catch (final ExecutionException e) {
                throw e.getCause() instanceof RuntimeException ? (RuntimeException) e.getCause() : new RuntimeException(e.getCause().getMessage(), e.getCause());
            }
        }
    }

    /**
     * Create a new access token. The token value is returned only in this response and
     * can&#39;t be retrieved later. If you lose it, create a new token.
     *
     * See also <a href="https://ngrok.com/docs/api-reference/personalaccesstokens/create">https://ngrok.com/docs/api-reference/personalaccesstokens/create</a>.
     *
     * @return a call builder for this API call
     */
    public CreateCallBuilder create(
    ) {
        return new CreateCallBuilder(
        );
    }
    
    /**
     * A builder object encapsulating state for an unsent Delete API call.
     */
    public class DeleteCallBuilder {
        private final String id;

        private DeleteCallBuilder(
            final String id
        ) {
            this.id = Objects.requireNonNull(id, "id is required");
        }
        
        /**
         * Initiates the API call asynchronously.
         *
         * @return a {@link CompletionStage} of {@link Void}
         */
        public CompletionStage<Void> call() {
            return apiClient.sendRequest(
                NgrokApiClient.HttpMethod.DELETE,
                "/access_tokens/" + this.id,
                Stream.empty(),
                Stream.empty(),
                Optional.empty()
            );
        }

        /**
         * Initiates the API call and blocks until it returns.
         *
         * @throws InterruptedException if the thread was interrupted during the call
         */
        public void blockingCall() throws InterruptedException {
            try {
                call().toCompletableFuture().get();
            } catch (final ExecutionException e) {
                throw e.getCause() instanceof RuntimeException ? (RuntimeException) e.getCause() : new RuntimeException(e.getCause().getMessage(), e.getCause());
            }
        }
    }

    /**
     * Delete an access token by ID. The token stops working within about two minutes
     * and disappears from Get/List, but is not permanently removed -- it may be
     * restored by an ngrok operator as part of a support request. Agents that
     * connected with the token disconnect when it stops working, and they cannot
     * reconnect with it.
     *
     * See also <a href="https://ngrok.com/docs/api-reference/personalaccesstokens/delete">https://ngrok.com/docs/api-reference/personalaccesstokens/delete</a>.
     *
     * @param id a resource identifier
     * @return a call builder for this API call
     */
    public DeleteCallBuilder delete(
        final String id
    ) {
        return new DeleteCallBuilder(
            id
        );
    }
    
    /**
     * A builder object encapsulating state for an unsent Revoke API call.
     */
    public class RevokeCallBuilder {
        private final String id;

        private RevokeCallBuilder(
            final String id
        ) {
            this.id = Objects.requireNonNull(id, "id is required");
        }
        
        /**
         * Initiates the API call asynchronously.
         *
         * @return a {@link CompletionStage} of {@link Void}
         */
        public CompletionStage<Void> call() {
            return apiClient.sendRequest(
                NgrokApiClient.HttpMethod.POST,
                "/access_tokens/" + this.id + "/revoke",
                Stream.empty(),
                Stream.empty(),
                Optional.empty()
            );
        }

        /**
         * Initiates the API call and blocks until it returns.
         *
         * @throws InterruptedException if the thread was interrupted during the call
         */
        public void blockingCall() throws InterruptedException {
            try {
                call().toCompletableFuture().get();
            } catch (final ExecutionException e) {
                throw e.getCause() instanceof RuntimeException ? (RuntimeException) e.getCause() : new RuntimeException(e.getCause().getMessage(), e.getCause());
            }
        }
    }

    /**
     * Revoke an access token by ID. The token stops working within about two minutes.
     * Unlike Delete, a revoked token remains visible in Get/List responses. Agents
     * that connected with the token disconnect when it stops working, and they cannot
     * reconnect with it.
     *
     * See also <a href="https://ngrok.com/docs/api-reference/personalaccesstokens/revoke">https://ngrok.com/docs/api-reference/personalaccesstokens/revoke</a>.
     *
     * @param id a resource identifier
     * @return a call builder for this API call
     */
    public RevokeCallBuilder revoke(
        final String id
    ) {
        return new RevokeCallBuilder(
            id
        );
    }
    
    /**
     * A builder object encapsulating state for an unsent Get API call.
     */
    public class GetCallBuilder {
        private final String id;

        private GetCallBuilder(
            final String id
        ) {
            this.id = Objects.requireNonNull(id, "id is required");
        }
        
        /**
         * Initiates the API call asynchronously.
         *
         * @return a {@link CompletionStage} of {@link PersonalAccessToken}
         */
        public CompletionStage<PersonalAccessToken> call() {
            return apiClient.sendRequest(
                NgrokApiClient.HttpMethod.GET,
                "/access_tokens/" + this.id,
                Stream.empty(),
                Stream.empty(),
                Optional.of(PersonalAccessToken.class)
            );
        }

        /**
         * Initiates the API call and blocks until it returns.
         *
         * @return {@link PersonalAccessToken}
         * @throws InterruptedException if the thread was interrupted during the call
         */
        public PersonalAccessToken blockingCall() throws InterruptedException {
            try {
                return call().toCompletableFuture().get();
            } catch (final ExecutionException e) {
                throw e.getCause() instanceof RuntimeException ? (RuntimeException) e.getCause() : new RuntimeException(e.getCause().getMessage(), e.getCause());
            }
        }
    }

    /**
     * Get an access token by ID.
     *
     * See also <a href="https://ngrok.com/docs/api-reference/personalaccesstokens/get">https://ngrok.com/docs/api-reference/personalaccesstokens/get</a>.
     *
     * @param id a resource identifier
     * @return a call builder for this API call
     */
    public GetCallBuilder get(
        final String id
    ) {
        return new GetCallBuilder(
            id
        );
    }
    
    /**
     * A builder object encapsulating state for an unsent List API call.
     */
    public class ListCallBuilder {
        private Optional<String> beforeId = Optional.empty();
        private Optional<String> limit = Optional.empty();
        private Optional<String> filter = Optional.empty();

        private ListCallBuilder(
        ) {
        }
        
        /**
         * Expects a resource ID as its input. Returns earlier entries in the result set,
         * sorted by ID.
         *
         * @param beforeId the value of the before_id parameter as a {@link String}
         * @return the call builder instance
         */
        public ListCallBuilder beforeId(final String beforeId) {
            this.beforeId = Optional.of(Objects.requireNonNull(beforeId, "beforeId is required"));
            return this;
        }

        /**
         * Expects a resource ID as its input. Returns earlier entries in the result set,
         * sorted by ID.
         *
         * @param beforeId the value of the before_id parameter as an {@link Optional} of {@link String}
         * @return the call builder instance
         */
        public ListCallBuilder beforeId(final Optional<String> beforeId) {
            this.beforeId = Objects.requireNonNull(beforeId, "beforeId is required");
            return this;
        }
        
        /**
         * Constrains the number of results in the dataset. See the <a
         * href="https://ngrok.com/docs/api/index#pagination">API Overview</a> for details.
         *
         * @param limit the value of the limit parameter as a {@link String}
         * @return the call builder instance
         */
        public ListCallBuilder limit(final String limit) {
            this.limit = Optional.of(Objects.requireNonNull(limit, "limit is required"));
            return this;
        }

        /**
         * Constrains the number of results in the dataset. See the <a
         * href="https://ngrok.com/docs/api/index#pagination">API Overview</a> for details.
         *
         * @param limit the value of the limit parameter as an {@link Optional} of {@link String}
         * @return the call builder instance
         */
        public ListCallBuilder limit(final Optional<String> limit) {
            this.limit = Objects.requireNonNull(limit, "limit is required");
            return this;
        }
        
        /**
         * A CEL expression to filter the list results. Supports logical and comparison
         * operators to match on fields such as <code>id</code>, <code>metadata</code>,
         * <code>created_at</code>, and more. See ngrok API Filtering for syntax and field
         * details: <a
         * href="https://ngrok.com/docs/api/api-filtering">https://ngrok.com/docs/api/api-filtering</a>.
         *
         * @param filter the value of the filter parameter as a {@link String}
         * @return the call builder instance
         */
        public ListCallBuilder filter(final String filter) {
            this.filter = Optional.of(Objects.requireNonNull(filter, "filter is required"));
            return this;
        }

        /**
         * A CEL expression to filter the list results. Supports logical and comparison
         * operators to match on fields such as <code>id</code>, <code>metadata</code>,
         * <code>created_at</code>, and more. See ngrok API Filtering for syntax and field
         * details: <a
         * href="https://ngrok.com/docs/api/api-filtering">https://ngrok.com/docs/api/api-filtering</a>.
         *
         * @param filter the value of the filter parameter as an {@link Optional} of {@link String}
         * @return the call builder instance
         */
        public ListCallBuilder filter(final Optional<String> filter) {
            this.filter = Objects.requireNonNull(filter, "filter is required");
            return this;
        }
        
        /**
         * Initiates the API call asynchronously.
         *
         * @return a {@link CompletionStage} of a {@link Page} of {@link PersonalAccessTokenList}
         */
        public CompletionStage<Page<PersonalAccessTokenList>> call() {
            return apiClient.sendRequest(
                NgrokApiClient.HttpMethod.GET,
                "/access_tokens",
                Stream.of(
                    new AbstractMap.SimpleEntry<>("before_id", this.beforeId.map(Function.identity())),
                    new AbstractMap.SimpleEntry<>("limit", this.limit.map(Function.identity())),
                    new AbstractMap.SimpleEntry<>("filter", this.filter.map(Function.identity()))
                ),
                Stream.empty(),
                Optional.of(PersonalAccessTokenList.class)
            ).thenApply(list -> new Page<>(apiClient, list));
        }

        /**
         * Initiates the API call and blocks until it returns.
         *
         * @return a {@link Page} of {@link PersonalAccessTokenList}
         * @throws InterruptedException if the thread was interrupted during the call
         */
        public Page<PersonalAccessTokenList> blockingCall() throws InterruptedException {
            try {
                return call().toCompletableFuture().get();
            } catch (final ExecutionException e) {
                throw e.getCause() instanceof RuntimeException ? (RuntimeException) e.getCause() : new RuntimeException(e.getCause().getMessage(), e.getCause());
            }
        }
    }

    /**
     * List all access tokens for this account
     *
     * See also <a href="https://ngrok.com/docs/api-reference/personalaccesstokens/list">https://ngrok.com/docs/api-reference/personalaccesstokens/list</a>.
     *
     * @return a call builder for this API call
     */
    public ListCallBuilder list(
    ) {
        return new ListCallBuilder(
        );
    }
    
    /**
     * A builder object encapsulating state for an unsent Update API call.
     */
    public class UpdateCallBuilder {
        private final String id;
        private Optional<String> description = Optional.empty();
        private Optional<java.util.List<String>> scopes = Optional.empty();
        private Optional<java.util.List<String>> acl = Optional.empty();

        private UpdateCallBuilder(
            final String id
        ) {
            this.id = Objects.requireNonNull(id, "id is required");
        }
        
        /**
         * human-readable description of this token. Optional, max 255 bytes.
         *
         * @param description the value of the description parameter as a {@link String}
         * @return the call builder instance
         */
        public UpdateCallBuilder description(final String description) {
            this.description = Optional.of(Objects.requireNonNull(description, "description is required"));
            return this;
        }

        /**
         * human-readable description of this token. Optional, max 255 bytes.
         *
         * @param description the value of the description parameter as an {@link Optional} of {@link String}
         * @return the call builder instance
         */
        public UpdateCallBuilder description(final Optional<String> description) {
            this.description = Objects.requireNonNull(description, "description is required");
            return this;
        }
        
        /**
         * replaces the token&#39;s scopes. Omit to keep them.
         *
         * @param scopes the value of the scopes parameter as a {@link java.util.List} of {@link String}
         * @return the call builder instance
         */
        public UpdateCallBuilder scopes(final java.util.List<String> scopes) {
            this.scopes = Optional.of(Objects.requireNonNull(scopes, "scopes is required"));
            return this;
        }

        /**
         * replaces the token&#39;s scopes. Omit to keep them.
         *
         * @param scopes the value of the scopes parameter as an {@link Optional} of {@link java.util.List} of {@link String}
         * @return the call builder instance
         */
        public UpdateCallBuilder scopes(final Optional<java.util.List<String>> scopes) {
            this.scopes = Objects.requireNonNull(scopes, "scopes is required");
            return this;
        }
        
        /**
         * replaces the token&#39;s acl rules. Omit to keep them. An empty list removes the
         * acl.
         *
         * @param acl the value of the acl parameter as a {@link java.util.List} of {@link String}
         * @return the call builder instance
         */
        public UpdateCallBuilder acl(final java.util.List<String> acl) {
            this.acl = Optional.of(Objects.requireNonNull(acl, "acl is required"));
            return this;
        }

        /**
         * replaces the token&#39;s acl rules. Omit to keep them. An empty list removes the
         * acl.
         *
         * @param acl the value of the acl parameter as an {@link Optional} of {@link java.util.List} of {@link String}
         * @return the call builder instance
         */
        public UpdateCallBuilder acl(final Optional<java.util.List<String>> acl) {
            this.acl = Objects.requireNonNull(acl, "acl is required");
            return this;
        }
        
        /**
         * Initiates the API call asynchronously.
         *
         * @return a {@link CompletionStage} of {@link PersonalAccessToken}
         */
        public CompletionStage<PersonalAccessToken> call() {
            return apiClient.sendRequest(
                NgrokApiClient.HttpMethod.PATCH,
                "/access_tokens/" + this.id,
                Stream.empty(),
                Stream.of(
                    new AbstractMap.SimpleEntry<>("description", this.description.map(Function.identity())),
                    new AbstractMap.SimpleEntry<>("scopes", Optional.of(this.scopes).filter(scopes -> !scopes.isEmpty()).map(Function.identity())),
                    new AbstractMap.SimpleEntry<>("acl", Optional.of(this.acl).filter(acl -> !acl.isEmpty()).map(Function.identity()))
                ),
                Optional.of(PersonalAccessToken.class)
            );
        }

        /**
         * Initiates the API call and blocks until it returns.
         *
         * @return {@link PersonalAccessToken}
         * @throws InterruptedException if the thread was interrupted during the call
         */
        public PersonalAccessToken blockingCall() throws InterruptedException {
            try {
                return call().toCompletableFuture().get();
            } catch (final ExecutionException e) {
                throw e.getCause() instanceof RuntimeException ? (RuntimeException) e.getCause() : new RuntimeException(e.getCause().getMessage(), e.getCause());
            }
        }
    }

    /**
     * Update the description, scopes, or acl of an access token by ID.
     *
     * See also <a href="https://ngrok.com/docs/api-reference/personalaccesstokens/update">https://ngrok.com/docs/api-reference/personalaccesstokens/update</a>.
     *
     * @param id unique identifier of the access token to update
     * @return a call builder for this API call
     */
    public UpdateCallBuilder update(
        final String id
    ) {
        return new UpdateCallBuilder(
            id
        );
    }
}
