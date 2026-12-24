# OAuth configuration for Meridian

The built-in quote provider requires a provider-issued OAuth client configuration. The public source tree does not contain `config.json`; this is why a stock fork can build successfully but reports "Unable to authenticate (application is not configured correctly)" at runtime.

Obtain configuration approved for this desktop fork from the quote service operator before enabling login. See [the provider's terms](https://www.portfolio-performance.app/terms) and [documentation](https://help.portfolio-performance.info/en/how-to/downloading-historical-prices/portfolioperformance/).

## Build with GitHub Actions

1. Open Settings > Secrets and variables > Actions in the Meridian repository.
2. Add a repository secret named `MERIDIAN_OAUTH_CONFIG` containing the approved configuration JSON.
3. Run the Montecristo Windows build workflow on `montecristo-edition`. The workflow validates the JSON and writes it into the source resource path before Maven compiles the product. If the secret is not set, the build still works but the built-in provider login remains unconfigured.
4. Sign in with your own Portfolio Performance ID in the compiled application.

## Local build

Place the approved JSON in:

`name.abuchen.portfolio/src/name/abuchen/portfolio/oauth/impl/config.json`

The file is gitignored to avoid accidental publication. Build the application as usual using the Java 21 JDK (see AGENTS.md).

## Configuration format

All seven keys must be present. The following is a template, not working credentials:

```json
{
  "clientId": "",
  "baseUrl": "",
  "authEndpoint": "",
  "tokenEndpoint": "",
  "revocationEndpoint": "",
  "authScope": "",
  "apiResource": ""
}
```

The login uses a public desktop OAuth client (authorization code with PKCE). The JSON is packaged into the application and therefore readable by anyone who obtains the build artifact. Do not put an OAuth client secret, password, access token, refresh token, or any other private credential in it. The Actions secret is only a way to avoid committing the configuration to Git; it does not make the packaged client configuration confidential.

Do not reuse another application's registered client configuration without the quote service operator's authorization. If no approved client configuration is available, choose a different supported quote feed in the security settings. Existing locally stored quotes do not need to be removed.

The existing OAuth flow, token storage, and signed-build checksum verification are unchanged.
