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
 * Tunnel Credentials are ngrok agent authtokens. They authorize the ngrok
 *  agent to connect the ngrok service as your account. They are installed with
 *  the <code>ngrok config add-authtoken</code> command or by specifying it in the
 * <code>ngrok.yml</code>
 *  configuration file with the <code>authtoken</code> property.
 *
 * See also <a href="https://ngrok.com/docs/api-reference/credentials">https://ngrok.com/docs/api-reference/credentials</a>.
 */
public class Credentials {
    private final NgrokApiClient apiClient;

    /**
     * Creates a new sub-client for Credentials.
     *
     * @param apiClient an instance of {@link com.ngrok.NgrokApiClient}
     */
    public Credentials(final NgrokApiClient apiClient) {
        this.apiClient = Objects.requireNonNull(apiClient, "apiClient is required");
    }
    
    /**
     * A builder object encapsulating state for an unsent Create API call.
     */
    public class CreateCallBuilder {
        private Optional<String> description = Optional.empty();
        private Optional<String> metadata = Optional.empty();
        private java.util.List<String> acl = java.util.Collections.emptyList();
        private Optional<String> ownerId = Optional.empty();

        private CreateCallBuilder(
        ) {
        }
        
        /**
         * human-readable description of who or what will use the credential to
         * authenticate. Optional, max 255 bytes.
         *
         * @param description the value of the description parameter as a {@link String}
         * @return the call builder instance
         */
        public CreateCallBuilder description(final String description) {
            this.description = Optional.of(Objects.requireNonNull(description, "description is required"));
            return this;
        }

        /**
         * human-readable description of who or what will use the credential to
         * authenticate. Optional, max 255 bytes.
         *
         * @param description the value of the description parameter as an {@link Optional} of {@link String}
         * @return the call builder instance
         */
        public CreateCallBuilder description(final Optional<String> description) {
            this.description = Objects.requireNonNull(description, "description is required");
            return this;
        }
        
        /**
         * arbitrary user-defined machine-readable data of this credential. Optional, max
         * 4096 bytes.
         *
         * @param metadata the value of the metadata parameter as a {@link String}
         * @return the call builder instance
         */
        public CreateCallBuilder metadata(final String metadata) {
            this.metadata = Optional.of(Objects.requireNonNull(metadata, "metadata is required"));
            return this;
        }

        /**
         * arbitrary user-defined machine-readable data of this credential. Optional, max
         * 4096 bytes.
         *
         * @param metadata the value of the metadata parameter as an {@link Optional} of {@link String}
         * @return the call builder instance
         */
        public CreateCallBuilder metadata(final Optional<String> metadata) {
            this.metadata = Objects.requireNonNull(metadata, "metadata is required");
            return this;
        }
        
        /**
         * optional list of ACL rules. If unspecified, the credential will have no
         * restrictions. ACL rules include the <code>bind</code> rule and the
         * <code>traffic_policy:deny</code> rule. The <code>bind</code> rule allows the
         * caller to restrict what domains, addresses, and labels the token is allowed to
         * bind. For example, to allow the token to open a tunnel on example.ngrok.io your
         * ACL would include the rule <code>bind:example.ngrok.io</code>. Bind rules for
         * domains may specify a leading wildcard to match multiple domains with a common
         * suffix. For example, you may specify a rule of <code>bind:*.example.com</code>
         * which will allow <code>x.example.com</code>, <code>y.example.com</code>,
         * <code>*.example.com</code>, etc. Bind rules for labels may specify a wildcard
         * key and/or value to match multiple labels. For example, you may specify a rule
         * of <code>bind:*=example</code> which will allow <code>x=example</code>,
         * <code>y=example</code>, etc. The <code>traffic_policy:deny</code> rule stops the
         * token from setting a Traffic Policy on its agent endpoints. Without it, an agent
         * can use a Traffic Policy to forward traffic to any other endpoint in the
         * account. This is true even when <code>bind</code> rules restrict the endpoints
         * it can create. A rule of <code>&#39;*&#39;</code> permits all binds. It does not
         * override <code>traffic_policy:deny</code>.
         *
         * @param acl the value of the acl parameter as a {@link java.util.List} of {@link String}
         * @return the call builder instance
         */
        public CreateCallBuilder acl(final java.util.List<String> acl) {
            this.acl = Objects.requireNonNull(acl, "acl is required");
            return this;
        }

        /**
         * optional list of ACL rules. If unspecified, the credential will have no
         * restrictions. ACL rules include the <code>bind</code> rule and the
         * <code>traffic_policy:deny</code> rule. The <code>bind</code> rule allows the
         * caller to restrict what domains, addresses, and labels the token is allowed to
         * bind. For example, to allow the token to open a tunnel on example.ngrok.io your
         * ACL would include the rule <code>bind:example.ngrok.io</code>. Bind rules for
         * domains may specify a leading wildcard to match multiple domains with a common
         * suffix. For example, you may specify a rule of <code>bind:*.example.com</code>
         * which will allow <code>x.example.com</code>, <code>y.example.com</code>,
         * <code>*.example.com</code>, etc. Bind rules for labels may specify a wildcard
         * key and/or value to match multiple labels. For example, you may specify a rule
         * of <code>bind:*=example</code> which will allow <code>x=example</code>,
         * <code>y=example</code>, etc. The <code>traffic_policy:deny</code> rule stops the
         * token from setting a Traffic Policy on its agent endpoints. Without it, an agent
         * can use a Traffic Policy to forward traffic to any other endpoint in the
         * account. This is true even when <code>bind</code> rules restrict the endpoints
         * it can create. A rule of <code>&#39;*&#39;</code> permits all binds. It does not
         * override <code>traffic_policy:deny</code>.
         *
         * @param acl the value of the acl parameter as an {@link Optional} of {@link java.util.List} of {@link String}
         * @return the call builder instance
         */
        public CreateCallBuilder acl(final Optional<java.util.List<String>> acl) {
            this.acl = Objects.requireNonNull(acl, "acl is required").orElse(java.util.Collections.emptyList());
            return this;
        }
        
        /**
         * If supplied at credential creation, ownership will be assigned to the specified
         * User or Service User. Only admins may specify an owner other than themselves.
         * Defaults to the authenticated User or Service User. Accepts one of: User ID,
         * User email, or SCIM User ID.
         *
         * @param ownerId the value of the owner_id parameter as a {@link String}
         * @return the call builder instance
         */
        public CreateCallBuilder ownerId(final String ownerId) {
            this.ownerId = Optional.of(Objects.requireNonNull(ownerId, "ownerId is required"));
            return this;
        }

        /**
         * If supplied at credential creation, ownership will be assigned to the specified
         * User or Service User. Only admins may specify an owner other than themselves.
         * Defaults to the authenticated User or Service User. Accepts one of: User ID,
         * User email, or SCIM User ID.
         *
         * @param ownerId the value of the owner_id parameter as an {@link Optional} of {@link String}
         * @return the call builder instance
         */
        public CreateCallBuilder ownerId(final Optional<String> ownerId) {
            this.ownerId = Objects.requireNonNull(ownerId, "ownerId is required");
            return this;
        }
        
        /**
         * Initiates the API call asynchronously.
         *
         * @return a {@link CompletionStage} of {@link Credential}
         */
        public CompletionStage<Credential> call() {
            return apiClient.sendRequest(
                NgrokApiClient.HttpMethod.POST,
                "/credentials",
                Stream.empty(),
                Stream.of(
                    new AbstractMap.SimpleEntry<>("description", this.description.map(Function.identity())),
                    new AbstractMap.SimpleEntry<>("metadata", this.metadata.map(Function.identity())),
                    new AbstractMap.SimpleEntry<>("acl", Optional.of(this.acl).filter(acl -> !acl.isEmpty()).map(Function.identity())),
                    new AbstractMap.SimpleEntry<>("owner_id", this.ownerId.map(Function.identity()))
                ),
                Optional.of(Credential.class)
            );
        }

        /**
         * Initiates the API call and blocks until it returns.
         *
         * @return {@link Credential}
         * @throws InterruptedException if the thread was interrupted during the call
         */
        public Credential blockingCall() throws InterruptedException {
            try {
                return call().toCompletableFuture().get();
            } catch (final ExecutionException e) {
                throw e.getCause() instanceof RuntimeException ? (RuntimeException) e.getCause() : new RuntimeException(e.getCause().getMessage(), e.getCause());
            }
        }
    }

    /**
     * Create a new tunnel authtoken credential. This authtoken credential can be used
     * to start a new tunnel session. The response to this API call is the only time
     * the generated token is available. If you need it for future use, you must save
     * it securely yourself.
     *
     * See also <a href="https://ngrok.com/docs/api-reference/credentials/create">https://ngrok.com/docs/api-reference/credentials/create</a>.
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
                "/credentials/" + this.id,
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
     * Delete a tunnel authtoken credential by ID
     *
     * See also <a href="https://ngrok.com/docs/api-reference/credentials/delete">https://ngrok.com/docs/api-reference/credentials/delete</a>.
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
         * @return a {@link CompletionStage} of {@link Credential}
         */
        public CompletionStage<Credential> call() {
            return apiClient.sendRequest(
                NgrokApiClient.HttpMethod.GET,
                "/credentials/" + this.id,
                Stream.empty(),
                Stream.empty(),
                Optional.of(Credential.class)
            );
        }

        /**
         * Initiates the API call and blocks until it returns.
         *
         * @return {@link Credential}
         * @throws InterruptedException if the thread was interrupted during the call
         */
        public Credential blockingCall() throws InterruptedException {
            try {
                return call().toCompletableFuture().get();
            } catch (final ExecutionException e) {
                throw e.getCause() instanceof RuntimeException ? (RuntimeException) e.getCause() : new RuntimeException(e.getCause().getMessage(), e.getCause());
            }
        }
    }

    /**
     * Get detailed information about a tunnel authtoken credential
     *
     * See also <a href="https://ngrok.com/docs/api-reference/credentials/get">https://ngrok.com/docs/api-reference/credentials/get</a>.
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
         * @return a {@link CompletionStage} of a {@link Page} of {@link CredentialList}
         */
        public CompletionStage<Page<CredentialList>> call() {
            return apiClient.sendRequest(
                NgrokApiClient.HttpMethod.GET,
                "/credentials",
                Stream.of(
                    new AbstractMap.SimpleEntry<>("before_id", this.beforeId.map(Function.identity())),
                    new AbstractMap.SimpleEntry<>("limit", this.limit.map(Function.identity())),
                    new AbstractMap.SimpleEntry<>("filter", this.filter.map(Function.identity()))
                ),
                Stream.empty(),
                Optional.of(CredentialList.class)
            ).thenApply(list -> new Page<>(apiClient, list));
        }

        /**
         * Initiates the API call and blocks until it returns.
         *
         * @return a {@link Page} of {@link CredentialList}
         * @throws InterruptedException if the thread was interrupted during the call
         */
        public Page<CredentialList> blockingCall() throws InterruptedException {
            try {
                return call().toCompletableFuture().get();
            } catch (final ExecutionException e) {
                throw e.getCause() instanceof RuntimeException ? (RuntimeException) e.getCause() : new RuntimeException(e.getCause().getMessage(), e.getCause());
            }
        }
    }

    /**
     * List all tunnel authtoken credentials on this account
     *
     * See also <a href="https://ngrok.com/docs/api-reference/credentials/list">https://ngrok.com/docs/api-reference/credentials/list</a>.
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
        private Optional<String> metadata = Optional.empty();
        private Optional<java.util.List<String>> acl = Optional.empty();

        private UpdateCallBuilder(
            final String id
        ) {
            this.id = Objects.requireNonNull(id, "id is required");
        }
        
        /**
         * human-readable description of who or what will use the credential to
         * authenticate. Optional, max 255 bytes.
         *
         * @param description the value of the description parameter as a {@link String}
         * @return the call builder instance
         */
        public UpdateCallBuilder description(final String description) {
            this.description = Optional.of(Objects.requireNonNull(description, "description is required"));
            return this;
        }

        /**
         * human-readable description of who or what will use the credential to
         * authenticate. Optional, max 255 bytes.
         *
         * @param description the value of the description parameter as an {@link Optional} of {@link String}
         * @return the call builder instance
         */
        public UpdateCallBuilder description(final Optional<String> description) {
            this.description = Objects.requireNonNull(description, "description is required");
            return this;
        }
        
        /**
         * arbitrary user-defined machine-readable data of this credential. Optional, max
         * 4096 bytes.
         *
         * @param metadata the value of the metadata parameter as a {@link String}
         * @return the call builder instance
         */
        public UpdateCallBuilder metadata(final String metadata) {
            this.metadata = Optional.of(Objects.requireNonNull(metadata, "metadata is required"));
            return this;
        }

        /**
         * arbitrary user-defined machine-readable data of this credential. Optional, max
         * 4096 bytes.
         *
         * @param metadata the value of the metadata parameter as an {@link Optional} of {@link String}
         * @return the call builder instance
         */
        public UpdateCallBuilder metadata(final Optional<String> metadata) {
            this.metadata = Objects.requireNonNull(metadata, "metadata is required");
            return this;
        }
        
        /**
         * optional list of ACL rules. If unspecified, the credential will have no
         * restrictions. ACL rules include the <code>bind</code> rule and the
         * <code>traffic_policy:deny</code> rule. The <code>bind</code> rule allows the
         * caller to restrict what domains, addresses, and labels the token is allowed to
         * bind. For example, to allow the token to open a tunnel on example.ngrok.io your
         * ACL would include the rule <code>bind:example.ngrok.io</code>. Bind rules for
         * domains may specify a leading wildcard to match multiple domains with a common
         * suffix. For example, you may specify a rule of <code>bind:*.example.com</code>
         * which will allow <code>x.example.com</code>, <code>y.example.com</code>,
         * <code>*.example.com</code>, etc. Bind rules for labels may specify a wildcard
         * key and/or value to match multiple labels. For example, you may specify a rule
         * of <code>bind:*=example</code> which will allow <code>x=example</code>,
         * <code>y=example</code>, etc. The <code>traffic_policy:deny</code> rule stops the
         * token from setting a Traffic Policy on its agent endpoints. Without it, an agent
         * can use a Traffic Policy to forward traffic to any other endpoint in the
         * account. This is true even when <code>bind</code> rules restrict the endpoints
         * it can create. A rule of <code>&#39;*&#39;</code> permits all binds. It does not
         * override <code>traffic_policy:deny</code>.
         *
         * @param acl the value of the acl parameter as a {@link java.util.List} of {@link String}
         * @return the call builder instance
         */
        public UpdateCallBuilder acl(final java.util.List<String> acl) {
            this.acl = Optional.of(Objects.requireNonNull(acl, "acl is required"));
            return this;
        }

        /**
         * optional list of ACL rules. If unspecified, the credential will have no
         * restrictions. ACL rules include the <code>bind</code> rule and the
         * <code>traffic_policy:deny</code> rule. The <code>bind</code> rule allows the
         * caller to restrict what domains, addresses, and labels the token is allowed to
         * bind. For example, to allow the token to open a tunnel on example.ngrok.io your
         * ACL would include the rule <code>bind:example.ngrok.io</code>. Bind rules for
         * domains may specify a leading wildcard to match multiple domains with a common
         * suffix. For example, you may specify a rule of <code>bind:*.example.com</code>
         * which will allow <code>x.example.com</code>, <code>y.example.com</code>,
         * <code>*.example.com</code>, etc. Bind rules for labels may specify a wildcard
         * key and/or value to match multiple labels. For example, you may specify a rule
         * of <code>bind:*=example</code> which will allow <code>x=example</code>,
         * <code>y=example</code>, etc. The <code>traffic_policy:deny</code> rule stops the
         * token from setting a Traffic Policy on its agent endpoints. Without it, an agent
         * can use a Traffic Policy to forward traffic to any other endpoint in the
         * account. This is true even when <code>bind</code> rules restrict the endpoints
         * it can create. A rule of <code>&#39;*&#39;</code> permits all binds. It does not
         * override <code>traffic_policy:deny</code>.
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
         * @return a {@link CompletionStage} of {@link Credential}
         */
        public CompletionStage<Credential> call() {
            return apiClient.sendRequest(
                NgrokApiClient.HttpMethod.PATCH,
                "/credentials/" + this.id,
                Stream.empty(),
                Stream.of(
                    new AbstractMap.SimpleEntry<>("description", this.description.map(Function.identity())),
                    new AbstractMap.SimpleEntry<>("metadata", this.metadata.map(Function.identity())),
                    new AbstractMap.SimpleEntry<>("acl", Optional.of(this.acl).filter(acl -> !acl.isEmpty()).map(Function.identity()))
                ),
                Optional.of(Credential.class)
            );
        }

        /**
         * Initiates the API call and blocks until it returns.
         *
         * @return {@link Credential}
         * @throws InterruptedException if the thread was interrupted during the call
         */
        public Credential blockingCall() throws InterruptedException {
            try {
                return call().toCompletableFuture().get();
            } catch (final ExecutionException e) {
                throw e.getCause() instanceof RuntimeException ? (RuntimeException) e.getCause() : new RuntimeException(e.getCause().getMessage(), e.getCause());
            }
        }
    }

    /**
     * Update attributes of an tunnel authtoken credential by ID
     *
     * See also <a href="https://ngrok.com/docs/api-reference/credentials/update">https://ngrok.com/docs/api-reference/credentials/update</a>.
     *
     * @param id the value of the <code>id</code> parameter as a {@link String}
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
