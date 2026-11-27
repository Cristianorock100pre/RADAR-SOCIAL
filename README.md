# RADAR SOCIAL

Aplicativo Android em Kotlin + Jetpack Compose.

## Estado atual
Primeiro protótipo de interface. Inclui:
- Tela inicial do Radar Social
- Controle visual de ativar/sair do radar
- Modo invisível
- Perfis fictícios identificados como demonstração

## Privacidade e segurança
- O protótipo não rastreia pessoas nem identifica quem está no ambiente.
- A presença deverá ser voluntária, por check-in em local/evento.
- Não usar GPS exato para exibir a posição de participantes.
- Solicitações de conexão devem exigir aceite explícito.
- Implementar bloqueio, denúncia, exclusão de conta e controles de visibilidade antes de qualquer lançamento.
- A descoberta e a comunicação precisam respeitar separação etária: menores não devem ser descobertos ou contatados por adultos.
- Não coletar dados do Instagram. Um link só poderá ser exibido se a própria pessoa o fornecer voluntariamente.

## Como abrir
1. Baixe ou clone este repositório.
2. Abra a pasta no Android Studio.
3. Aguarde a sincronização do Gradle.
4. Execute o app em um emulador ou aparelho Android.

## Próximas etapas
1. Criar fluxo de cadastro e autenticação.
2. Implementar check-in por QR Code/código do evento.
3. Implementar presença temporária e consentimento.
4. Implementar moderação, bloqueio e denúncia.
5. Adicionar backend seguro e regras de acesso.
6. Testes de privacidade e segurança antes da distribuição.

Este repositório ainda não contém APK pronto nem backend conectado.
