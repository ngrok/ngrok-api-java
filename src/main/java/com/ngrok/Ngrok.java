/* Code generated for API Clients. DO NOT EDIT. */

package com.ngrok;

import com.ngrok.services.*;

import java.util.Objects;

/**
 * Main entry point for the ngrok API.
 */
public class Ngrok {
    private final NgrokApiClient apiClient;

    /**
     * Creates a new ngrok API instance using the default API client.
     *
     * @param apiKey access token or API key used to access the ngrok API
     * @return an ngrok API instance
     */
    public static Ngrok createDefault(final String apiKey) {
        return new Ngrok(DefaultNgrokApiClient.newBuilder(apiKey).build());
    }

    /**
     * Creates a new ngrok API instance using the default API client.
     *
     * The access token or API key is pulled from the environment variable <code>NGROK_API_KEY</code>.
     *
     * @return an ngrok API instance
     */
    public static Ngrok createDefault() {
        return createDefault(System.getenv("NGROK_API_KEY"));
    }

    /**
     * Create a new ngrok API instance.
     *
     * @param apiClient an instance of {@link NgrokApiClient}
     * @see DefaultNgrokApiClient
     */
    public Ngrok(final NgrokApiClient apiClient) {
        this.apiClient = Objects.requireNonNull(apiClient, "apiClient is required");
    }
    
    /**
     * Abuse Reports allow you to submit take-down requests for URLs hosted by
     *  ngrok that violate ngrok&#39;s terms of service.
     *
     * See also <a href="https://ngrok.com/docs/api-reference/abusereports">https://ngrok.com/docs/api-reference/abusereports</a>.
     *
     * @return a service client
     */
    public AbuseReports abuseReports() {
        return new AbuseReports(this.apiClient);
    }
    
    /**
     * Access tokens are scoped bearer credentials for the ngrok agent, the ngrok
     *  API, and the ngrok MCP server. A token acts as its owner, a user or a
     *  service user, and can use only its scopes, and only while the owner&#39;s
     *  current role still grants them. The token value is returned only when it
     *  is created; store it securely.
     *
     * See also <a href="https://ngrok.com/docs/api-reference/personalaccesstokens">https://ngrok.com/docs/api-reference/personalaccesstokens</a>.
     *
     * @return a service client
     */
    public PersonalAccessTokens personalAccessTokens() {
        return new PersonalAccessTokens(this.apiClient);
    }
    
    /**
     * Creates a service client for AgentIngresses.
     *
     * See also <a href="https://ngrok.com/docs/api-reference/agentingresses">https://ngrok.com/docs/api-reference/agentingresses</a>.
     *
     * @return a service client
     */
    public AgentIngresses agentIngresses() {
        return new AgentIngresses(this.apiClient);
    }
    
    /**
     * API Keys are used to authenticate to the <a
     * href="https://ngrok.com/docs/api#authentication">ngrok
     *  API</a>. You may use the API itself
     *  to provision and manage API Keys but you&#39;ll need to provision your first
     * API
     *  key from the <a href="https://dashboard.ngrok.com/api-keys">API Keys page</a>
     * on your
     *  ngrok.com dashboard.
     *
     * See also <a href="https://ngrok.com/docs/api-reference/apikeys">https://ngrok.com/docs/api-reference/apikeys</a>.
     *
     * @return a service client
     */
    public ApiKeys apiKeys() {
        return new ApiKeys(this.apiClient);
    }
    
    /**
     * Creates a service client for ApplicationSessions.
     *
     * See also <a href="https://ngrok.com/docs/api-reference/applicationsessions">https://ngrok.com/docs/api-reference/applicationsessions</a>.
     *
     * @return a service client
     */
    public ApplicationSessions applicationSessions() {
        return new ApplicationSessions(this.apiClient);
    }
    
    /**
     * Creates a service client for ApplicationUsers.
     *
     * See also <a href="https://ngrok.com/docs/api-reference/applicationusers">https://ngrok.com/docs/api-reference/applicationusers</a>.
     *
     * @return a service client
     */
    public ApplicationUsers applicationUsers() {
        return new ApplicationUsers(this.apiClient);
    }
    
    /**
     * Tunnel Sessions represent instances of ngrok agents or SSH reverse tunnel
     *  sessions that are running and connected to the ngrok service. Each tunnel
     *  session can include one or more Tunnels.
     *
     * See also <a href="https://ngrok.com/docs/api-reference/tunnelsessions">https://ngrok.com/docs/api-reference/tunnelsessions</a>.
     *
     * @return a service client
     */
    public TunnelSessions tunnelSessions() {
        return new TunnelSessions(this.apiClient);
    }
    
    /**
     * Creates a service client for BotUsers.
     *
     * See also <a href="https://ngrok.com/docs/api-reference/botusers">https://ngrok.com/docs/api-reference/botusers</a>.
     *
     * @return a service client
     */
    public BotUsers botUsers() {
        return new BotUsers(this.apiClient);
    }
    
    /**
     * Certificate Authorities are x509 certificates that are used to sign other
     *  x509 certificates. Attach a Certificate Authority to the Mutual TLS module
     *  to verify that the TLS certificate presented by a client has been signed by
     *  this CA. Certificate Authorities  are used only for mTLS validation only and
     *  thus a private key is not included in the resource.
     *
     * See also <a href="https://ngrok.com/docs/api-reference/certificateauthorities">https://ngrok.com/docs/api-reference/certificateauthorities</a>.
     *
     * @return a service client
     */
    public CertificateAuthorities certificateAuthorities() {
        return new CertificateAuthorities(this.apiClient);
    }
    
    /**
     * Tunnel Credentials are ngrok agent authtokens. They authorize the ngrok
     *  agent to connect the ngrok service as your account. They are installed with
     *  the <code>ngrok config add-authtoken</code> command or by specifying it in the
     * <code>ngrok.yml</code>
     *  configuration file with the <code>authtoken</code> property.
     *
     * See also <a href="https://ngrok.com/docs/api-reference/credentials">https://ngrok.com/docs/api-reference/credentials</a>.
     *
     * @return a service client
     */
    public Credentials credentials() {
        return new Credentials(this.apiClient);
    }
    
    /**
     * Endpoints provides an API for querying the endpoint objects
     *  which define what tunnel or edge is used to serve a hostport.
     *  Only active endpoints associated with a tunnel or backend are returned.
     *
     * See also <a href="https://ngrok.com/docs/api-reference/endpoints">https://ngrok.com/docs/api-reference/endpoints</a>.
     *
     * @return a service client
     */
    public Endpoints endpoints() {
        return new Endpoints(this.apiClient);
    }
    
    /**
     * Creates a service client for EventDestinations.
     *
     * See also <a href="https://ngrok.com/docs/api-reference/eventdestinations">https://ngrok.com/docs/api-reference/eventdestinations</a>.
     *
     * @return a service client
     */
    public EventDestinations eventDestinations() {
        return new EventDestinations(this.apiClient);
    }
    
    /**
     * Creates a service client for EventSubscriptions.
     *
     * See also <a href="https://ngrok.com/docs/api-reference/eventsubscriptions">https://ngrok.com/docs/api-reference/eventsubscriptions</a>.
     *
     * @return a service client
     */
    public EventSubscriptions eventSubscriptions() {
        return new EventSubscriptions(this.apiClient);
    }
    
    /**
     * Creates a service client for EventSources.
     *
     * See also <a href="https://ngrok.com/docs/api-reference/eventsources">https://ngrok.com/docs/api-reference/eventsources</a>.
     *
     * @return a service client
     */
    public EventSources eventSources() {
        return new EventSources(this.apiClient);
    }
    
    /**
     * IP Policies are reusable groups of CIDR ranges with an <code>allow</code> or
     * <code>deny</code>
     *  action. They can be attached to endpoints via the Endpoint Configuration IP
     *  Policy module. They can also be used with IP Restrictions to control source
     *  IP ranges that can start tunnel sessions and connect to the API and dashboard.
     *
     * See also <a href="https://ngrok.com/docs/api-reference/ippolicies">https://ngrok.com/docs/api-reference/ippolicies</a>.
     *
     * @return a service client
     */
    public IpPolicies ipPolicies() {
        return new IpPolicies(this.apiClient);
    }
    
    /**
     * IP Policy Rules are the IPv4 or IPv6 CIDRs entries that
     *  make up an IP Policy.
     *
     * See also <a href="https://ngrok.com/docs/api-reference/ippolicyrules">https://ngrok.com/docs/api-reference/ippolicyrules</a>.
     *
     * @return a service client
     */
    public IpPolicyRules ipPolicyRules() {
        return new IpPolicyRules(this.apiClient);
    }
    
    /**
     * An IP restriction is a restriction placed on the CIDRs that are allowed to
     *  initiate traffic to a specific aspect of your ngrok account. An IP
     *  restriction has a type which defines the ingress it applies to. IP
     *  restrictions can be used to enforce the source IPs that can make API
     *  requests, log in to the dashboard, start ngrok agents, and connect to your
     *  public-facing endpoints.
     *
     * See also <a href="https://ngrok.com/docs/api-reference/iprestrictions">https://ngrok.com/docs/api-reference/iprestrictions</a>.
     *
     * @return a service client
     */
    public IpRestrictions ipRestrictions() {
        return new IpRestrictions(this.apiClient);
    }
    
    /**
     * Reserved Addresses are TCP addresses that can be used to listen for traffic.
     *  TCP address hostnames and ports are assigned by ngrok, they cannot be
     *  chosen.
     *
     * See also <a href="https://ngrok.com/docs/api-reference/reservedaddrs">https://ngrok.com/docs/api-reference/reservedaddrs</a>.
     *
     * @return a service client
     */
    public ReservedAddrs reservedAddrs() {
        return new ReservedAddrs(this.apiClient);
    }
    
    /**
     * Reserved Domains are hostnames that you can listen for traffic on. Domains
     *  can be used to listen for http, https, or tls traffic. You may use a domain
     *  that you own by creating a CNAME record specified in the returned resource.
     *  This CNAME record points traffic for that domain to ngrok&#39;s edge servers.
     *
     * See also <a href="https://ngrok.com/docs/api-reference/reserveddomains">https://ngrok.com/docs/api-reference/reserveddomains</a>.
     *
     * @return a service client
     */
    public ReservedDomains reservedDomains() {
        return new ReservedDomains(this.apiClient);
    }
    
    /**
     * Secrets is an api service for securely storing and managing sensitive data such
     * as secrets, credentials, and tokens.
     *
     * See also <a href="https://ngrok.com/docs/api-reference/secrets">https://ngrok.com/docs/api-reference/secrets</a>.
     *
     * @return a service client
     */
    public Secrets secrets() {
        return new Secrets(this.apiClient);
    }
    
    /**
     * Creates a service client for ServiceUsers.
     *
     * See also <a href="https://ngrok.com/docs/api-reference/serviceusers">https://ngrok.com/docs/api-reference/serviceusers</a>.
     *
     * @return a service client
     */
    public ServiceUsers serviceUsers() {
        return new ServiceUsers(this.apiClient);
    }
    
    /**
     * An SSH Certificate Authority is a pair of an SSH Certificate and its private
     *  key that can be used to sign other SSH host and user certificates.
     *
     * See also <a href="https://ngrok.com/docs/api-reference/sshcertificateauthorities">https://ngrok.com/docs/api-reference/sshcertificateauthorities</a>.
     *
     * @return a service client
     */
    public SshCertificateAuthorities sshCertificateAuthorities() {
        return new SshCertificateAuthorities(this.apiClient);
    }
    
    /**
     * SSH Credentials are SSH public keys that can be used to start SSH tunnels
     *  via the ngrok SSH tunnel gateway.
     *
     * See also <a href="https://ngrok.com/docs/api-reference/sshcredentials">https://ngrok.com/docs/api-reference/sshcredentials</a>.
     *
     * @return a service client
     */
    public SshCredentials sshCredentials() {
        return new SshCredentials(this.apiClient);
    }
    
    /**
     * SSH Host Certificates along with the corresponding private key allows an SSH
     *  server to assert its authenticity to connecting SSH clients who trust the
     *  SSH Certificate Authority that was used to sign the certificate.
     *
     * See also <a href="https://ngrok.com/docs/api-reference/sshhostcertificates">https://ngrok.com/docs/api-reference/sshhostcertificates</a>.
     *
     * @return a service client
     */
    public SshHostCertificates sshHostCertificates() {
        return new SshHostCertificates(this.apiClient);
    }
    
    /**
     * SSH User Certificates are presented by SSH clients when connecting to an SSH
     *  server to authenticate their connection. The SSH server must trust the SSH
     *  Certificate Authority used to sign the certificate.
     *
     * See also <a href="https://ngrok.com/docs/api-reference/sshusercertificates">https://ngrok.com/docs/api-reference/sshusercertificates</a>.
     *
     * @return a service client
     */
    public SshUserCertificates sshUserCertificates() {
        return new SshUserCertificates(this.apiClient);
    }
    
    /**
     * TLS Certificates are pairs of x509 certificates and their matching private
     *  key that can be used to terminate TLS traffic. TLS certificates are unused
     *  until they are attached to a Domain. TLS Certificates may also be
     *  provisioned by ngrok automatically for domains on which you have enabled
     *  automated certificate provisioning.
     *
     * See also <a href="https://ngrok.com/docs/api-reference/tlscertificates">https://ngrok.com/docs/api-reference/tlscertificates</a>.
     *
     * @return a service client
     */
    public TlsCertificates tlsCertificates() {
        return new TlsCertificates(this.apiClient);
    }
    
    /**
     * Tunnels provide endpoints to access services exposed by a running ngrok
     *  agent tunnel session or an SSH reverse tunnel session.
     *
     * See also <a href="https://ngrok.com/docs/api-reference/tunnels">https://ngrok.com/docs/api-reference/tunnels</a>.
     *
     * @return a service client
     */
    public Tunnels tunnels() {
        return new Tunnels(this.apiClient);
    }
    
    /**
     * Vaults is an api service for securely storing and managing sensitive data such
     * as secrets, credentials, and tokens.
     *
     * See also <a href="https://ngrok.com/docs/api-reference/vaults">https://ngrok.com/docs/api-reference/vaults</a>.
     *
     * @return a service client
     */
    public Vaults vaults() {
        return new Vaults(this.apiClient);
    }
    
    /**
     * Creates a namespace object for Backends.
     *
     * @return a namespace object
     */
    public BackendsNamespace backends() {
        return new BackendsNamespace();
    }
    
    /**
     * Creates a namespace object for Edges.
     *
     * @return a namespace object
     */
    public EdgesNamespace edges() {
        return new EdgesNamespace();
    }
    
    /**
     * Creates a namespace object for EdgeModules.
     *
     * @return a namespace object
     */
    public EdgeModulesNamespace edgeModules() {
        return new EdgeModulesNamespace();
    }
    
    /**
     * A namespace object for Backends.
     */
    public class BackendsNamespace {
        private BackendsNamespace() {}
        
        /**
         * A Failover backend defines failover behavior within a list of referenced
         *  backends. Traffic is sent to the first backend in the list. If that backend
         *  is offline or no connection can be established, ngrok attempts to connect to
         *  the next backend in the list until one is successful.
         *
         * See also <a href="https://ngrok.com/docs/api-reference/failoverbackends">https://ngrok.com/docs/api-reference/failoverbackends</a>
         *
         * @return a service client
         */
        public FailoverBackends failover() {
            return new FailoverBackends(Ngrok.this.apiClient);
        }
        
        /**
         * Creates a service client for {@link HttpResponseBackends}.
         *
         * See also <a href="https://ngrok.com/docs/api-reference/httpresponsebackends">https://ngrok.com/docs/api-reference/httpresponsebackends</a>
         *
         * @return a service client
         */
        public HttpResponseBackends httpResponse() {
            return new HttpResponseBackends(Ngrok.this.apiClient);
        }
        
        /**
         * A static backend sends traffic to a TCP address (hostname and port) that
         *  is reachable on the public internet.
         *
         * See also <a href="https://ngrok.com/docs/api-reference/staticbackends">https://ngrok.com/docs/api-reference/staticbackends</a>
         *
         * @return a service client
         */
        public StaticBackends staticAddress() {
            return new StaticBackends(Ngrok.this.apiClient);
        }
        
        /**
         * A Tunnel Group Backend balances traffic among all online tunnels that match
         *  a label selector.
         *
         * See also <a href="https://ngrok.com/docs/api-reference/tunnelgroupbackends">https://ngrok.com/docs/api-reference/tunnelgroupbackends</a>
         *
         * @return a service client
         */
        public TunnelGroupBackends tunnelGroup() {
            return new TunnelGroupBackends(Ngrok.this.apiClient);
        }
        
        /**
         * A Weighted Backend balances traffic among the referenced backends. Traffic
         *  is assigned proportionally to each based on its weight. The percentage of
         *  traffic is calculated by dividing a backend&#39;s weight by the sum of all
         *  weights.
         *
         * See also <a href="https://ngrok.com/docs/api-reference/weightedbackends">https://ngrok.com/docs/api-reference/weightedbackends</a>
         *
         * @return a service client
         */
        public WeightedBackends weighted() {
            return new WeightedBackends(Ngrok.this.apiClient);
        }
        
    }
    /**
     * A namespace object for Edges.
     */
    public class EdgesNamespace {
        private EdgesNamespace() {}
        
        /**
         * Creates a service client for {@link EdgesHttpsRoutes}.
         *
         * See also <a href="https://ngrok.com/docs/api-reference/edgeshttpsroutes">https://ngrok.com/docs/api-reference/edgeshttpsroutes</a>
         *
         * @return a service client
         */
        public EdgesHttpsRoutes httpsRoutes() {
            return new EdgesHttpsRoutes(Ngrok.this.apiClient);
        }
        
        /**
         * Creates a service client for {@link EdgesHttps}.
         *
         * See also <a href="https://ngrok.com/docs/api-reference/edgeshttps">https://ngrok.com/docs/api-reference/edgeshttps</a>
         *
         * @return a service client
         */
        public EdgesHttps https() {
            return new EdgesHttps(Ngrok.this.apiClient);
        }
        
        /**
         * Creates a service client for {@link EdgesTcp}.
         *
         * See also <a href="https://ngrok.com/docs/api-reference/edgestcp">https://ngrok.com/docs/api-reference/edgestcp</a>
         *
         * @return a service client
         */
        public EdgesTcp tcp() {
            return new EdgesTcp(Ngrok.this.apiClient);
        }
        
        /**
         * Creates a service client for {@link EdgesTls}.
         *
         * See also <a href="https://ngrok.com/docs/api-reference/edgestls">https://ngrok.com/docs/api-reference/edgestls</a>
         *
         * @return a service client
         */
        public EdgesTls tls() {
            return new EdgesTls(Ngrok.this.apiClient);
        }
        
    }
    /**
     * A namespace object for EdgeModules.
     */
    public class EdgeModulesNamespace {
        private EdgeModulesNamespace() {}
        
        /**
         * Creates a service client for {@link HttpsEdgeMutualTlsModule}.
         *
         * See also <a href="https://ngrok.com/docs/api-reference/httpsedgemutualtlsmodule">https://ngrok.com/docs/api-reference/httpsedgemutualtlsmodule</a>
         *
         * @return a service client
         */
        public HttpsEdgeMutualTlsModule httpsEdgeMutualTls() {
            return new HttpsEdgeMutualTlsModule(Ngrok.this.apiClient);
        }
        
        /**
         * Creates a service client for {@link HttpsEdgeTlsTerminationModule}.
         *
         * See also <a href="https://ngrok.com/docs/api-reference/httpsedgetlsterminationmodule">https://ngrok.com/docs/api-reference/httpsedgetlsterminationmodule</a>
         *
         * @return a service client
         */
        public HttpsEdgeTlsTerminationModule httpsEdgeTlsTermination() {
            return new HttpsEdgeTlsTerminationModule(Ngrok.this.apiClient);
        }
        
        /**
         * Creates a service client for {@link EdgeRouteBackendModule}.
         *
         * See also <a href="https://ngrok.com/docs/api-reference/edgeroutebackendmodule">https://ngrok.com/docs/api-reference/edgeroutebackendmodule</a>
         *
         * @return a service client
         */
        public EdgeRouteBackendModule httpsEdgeRouteBackend() {
            return new EdgeRouteBackendModule(Ngrok.this.apiClient);
        }
        
        /**
         * Creates a service client for {@link EdgeRouteIpRestrictionModule}.
         *
         * See also <a href="https://ngrok.com/docs/api-reference/edgerouteiprestrictionmodule">https://ngrok.com/docs/api-reference/edgerouteiprestrictionmodule</a>
         *
         * @return a service client
         */
        public EdgeRouteIpRestrictionModule httpsEdgeRouteIpRestriction() {
            return new EdgeRouteIpRestrictionModule(Ngrok.this.apiClient);
        }
        
        /**
         * Creates a service client for {@link EdgeRouteRequestHeadersModule}.
         *
         * See also <a href="https://ngrok.com/docs/api-reference/edgerouterequestheadersmodule">https://ngrok.com/docs/api-reference/edgerouterequestheadersmodule</a>
         *
         * @return a service client
         */
        public EdgeRouteRequestHeadersModule httpsEdgeRouteRequestHeaders() {
            return new EdgeRouteRequestHeadersModule(Ngrok.this.apiClient);
        }
        
        /**
         * Creates a service client for {@link EdgeRouteResponseHeadersModule}.
         *
         * See also <a href="https://ngrok.com/docs/api-reference/edgerouteresponseheadersmodule">https://ngrok.com/docs/api-reference/edgerouteresponseheadersmodule</a>
         *
         * @return a service client
         */
        public EdgeRouteResponseHeadersModule httpsEdgeRouteResponseHeaders() {
            return new EdgeRouteResponseHeadersModule(Ngrok.this.apiClient);
        }
        
        /**
         * Creates a service client for {@link EdgeRouteCompressionModule}.
         *
         * See also <a href="https://ngrok.com/docs/api-reference/edgeroutecompressionmodule">https://ngrok.com/docs/api-reference/edgeroutecompressionmodule</a>
         *
         * @return a service client
         */
        public EdgeRouteCompressionModule httpsEdgeRouteCompression() {
            return new EdgeRouteCompressionModule(Ngrok.this.apiClient);
        }
        
        /**
         * Creates a service client for {@link EdgeRouteCircuitBreakerModule}.
         *
         * See also <a href="https://ngrok.com/docs/api-reference/edgeroutecircuitbreakermodule">https://ngrok.com/docs/api-reference/edgeroutecircuitbreakermodule</a>
         *
         * @return a service client
         */
        public EdgeRouteCircuitBreakerModule httpsEdgeRouteCircuitBreaker() {
            return new EdgeRouteCircuitBreakerModule(Ngrok.this.apiClient);
        }
        
        /**
         * Creates a service client for {@link EdgeRouteWebhookVerificationModule}.
         *
         * See also <a href="https://ngrok.com/docs/api-reference/edgeroutewebhookverificationmodule">https://ngrok.com/docs/api-reference/edgeroutewebhookverificationmodule</a>
         *
         * @return a service client
         */
        public EdgeRouteWebhookVerificationModule httpsEdgeRouteWebhookVerification() {
            return new EdgeRouteWebhookVerificationModule(Ngrok.this.apiClient);
        }
        
        /**
         * Creates a service client for {@link EdgeRouteOAuthModule}.
         *
         * See also <a href="https://ngrok.com/docs/api-reference/edgerouteoauthmodule">https://ngrok.com/docs/api-reference/edgerouteoauthmodule</a>
         *
         * @return a service client
         */
        public EdgeRouteOAuthModule httpsEdgeRouteOauth() {
            return new EdgeRouteOAuthModule(Ngrok.this.apiClient);
        }
        
        /**
         * Creates a service client for {@link EdgeRouteSamlModule}.
         *
         * See also <a href="https://ngrok.com/docs/api-reference/edgeroutesamlmodule">https://ngrok.com/docs/api-reference/edgeroutesamlmodule</a>
         *
         * @return a service client
         */
        public EdgeRouteSamlModule httpsEdgeRouteSaml() {
            return new EdgeRouteSamlModule(Ngrok.this.apiClient);
        }
        
        /**
         * Creates a service client for {@link EdgeRouteOidcModule}.
         *
         * See also <a href="https://ngrok.com/docs/api-reference/edgerouteoidcmodule">https://ngrok.com/docs/api-reference/edgerouteoidcmodule</a>
         *
         * @return a service client
         */
        public EdgeRouteOidcModule httpsEdgeRouteOidc() {
            return new EdgeRouteOidcModule(Ngrok.this.apiClient);
        }
        
        /**
         * Creates a service client for {@link EdgeRouteWebsocketTcpConverterModule}.
         *
         * See also <a href="https://ngrok.com/docs/api-reference/edgeroutewebsockettcpconvertermodule">https://ngrok.com/docs/api-reference/edgeroutewebsockettcpconvertermodule</a>
         *
         * @return a service client
         */
        public EdgeRouteWebsocketTcpConverterModule httpsEdgeRouteWebsocketTcpConverter() {
            return new EdgeRouteWebsocketTcpConverterModule(Ngrok.this.apiClient);
        }
        
        /**
         * Creates a service client for {@link EdgeRouteUserAgentFilterModule}.
         *
         * See also <a href="https://ngrok.com/docs/api-reference/edgerouteuseragentfiltermodule">https://ngrok.com/docs/api-reference/edgerouteuseragentfiltermodule</a>
         *
         * @return a service client
         */
        public EdgeRouteUserAgentFilterModule httpsEdgeRouteUserAgentFilter() {
            return new EdgeRouteUserAgentFilterModule(Ngrok.this.apiClient);
        }
        
        /**
         * Creates a service client for {@link EdgeRouteTrafficPolicyModule}.
         *
         * See also <a href="https://ngrok.com/docs/api-reference/edgeroutetrafficpolicymodule">https://ngrok.com/docs/api-reference/edgeroutetrafficpolicymodule</a>
         *
         * @return a service client
         */
        public EdgeRouteTrafficPolicyModule httpsEdgeRouteTrafficPolicy() {
            return new EdgeRouteTrafficPolicyModule(Ngrok.this.apiClient);
        }
        
        /**
         * Creates a service client for {@link TcpEdgeBackendModule}.
         *
         * See also <a href="https://ngrok.com/docs/api-reference/tcpedgebackendmodule">https://ngrok.com/docs/api-reference/tcpedgebackendmodule</a>
         *
         * @return a service client
         */
        public TcpEdgeBackendModule tcpEdgeBackend() {
            return new TcpEdgeBackendModule(Ngrok.this.apiClient);
        }
        
        /**
         * Creates a service client for {@link TcpEdgeIpRestrictionModule}.
         *
         * See also <a href="https://ngrok.com/docs/api-reference/tcpedgeiprestrictionmodule">https://ngrok.com/docs/api-reference/tcpedgeiprestrictionmodule</a>
         *
         * @return a service client
         */
        public TcpEdgeIpRestrictionModule tcpEdgeIpRestriction() {
            return new TcpEdgeIpRestrictionModule(Ngrok.this.apiClient);
        }
        
        /**
         * Creates a service client for {@link TcpEdgeTrafficPolicyModule}.
         *
         * See also <a href="https://ngrok.com/docs/api-reference/tcpedgetrafficpolicymodule">https://ngrok.com/docs/api-reference/tcpedgetrafficpolicymodule</a>
         *
         * @return a service client
         */
        public TcpEdgeTrafficPolicyModule tcpEdgeTrafficPolicy() {
            return new TcpEdgeTrafficPolicyModule(Ngrok.this.apiClient);
        }
        
        /**
         * Creates a service client for {@link TlsEdgeBackendModule}.
         *
         * See also <a href="https://ngrok.com/docs/api-reference/tlsedgebackendmodule">https://ngrok.com/docs/api-reference/tlsedgebackendmodule</a>
         *
         * @return a service client
         */
        public TlsEdgeBackendModule tlsEdgeBackend() {
            return new TlsEdgeBackendModule(Ngrok.this.apiClient);
        }
        
        /**
         * Creates a service client for {@link TlsEdgeIpRestrictionModule}.
         *
         * See also <a href="https://ngrok.com/docs/api-reference/tlsedgeiprestrictionmodule">https://ngrok.com/docs/api-reference/tlsedgeiprestrictionmodule</a>
         *
         * @return a service client
         */
        public TlsEdgeIpRestrictionModule tlsEdgeIpRestriction() {
            return new TlsEdgeIpRestrictionModule(Ngrok.this.apiClient);
        }
        
        /**
         * Creates a service client for {@link TlsEdgeMutualTlsModule}.
         *
         * See also <a href="https://ngrok.com/docs/api-reference/tlsedgemutualtlsmodule">https://ngrok.com/docs/api-reference/tlsedgemutualtlsmodule</a>
         *
         * @return a service client
         */
        public TlsEdgeMutualTlsModule tlsEdgeMutualTls() {
            return new TlsEdgeMutualTlsModule(Ngrok.this.apiClient);
        }
        
        /**
         * Creates a service client for {@link TlsEdgeTlsTerminationModule}.
         *
         * See also <a href="https://ngrok.com/docs/api-reference/tlsedgetlsterminationmodule">https://ngrok.com/docs/api-reference/tlsedgetlsterminationmodule</a>
         *
         * @return a service client
         */
        public TlsEdgeTlsTerminationModule tlsEdgeTlsTermination() {
            return new TlsEdgeTlsTerminationModule(Ngrok.this.apiClient);
        }
        
        /**
         * Creates a service client for {@link TlsEdgeTrafficPolicyModule}.
         *
         * See also <a href="https://ngrok.com/docs/api-reference/tlsedgetrafficpolicymodule">https://ngrok.com/docs/api-reference/tlsedgetrafficpolicymodule</a>
         *
         * @return a service client
         */
        public TlsEdgeTrafficPolicyModule tlsEdgeTrafficPolicy() {
            return new TlsEdgeTrafficPolicyModule(Ngrok.this.apiClient);
        }
        
    }
}
