# RAIO-X — Radiografia de Redes Móveis

Aplicação Android nativa para diagnóstico e análise de redes móveis.

## Estado atual

**Fase 1 — Fundação do projeto.** Inclui:
- Kotlin 2.0.20 e Jetpack Compose Material 3
- MVVM e Hilt
- Room para histórico
- DataStore para preferências
- Navegação inicial
- Tema escuro verde/ciano
- GitHub Actions para testes e APK debug

Os ecrãs dos módulos são, nesta fase, pontos de navegação e informação. Não representam medições de rede implementadas.

## Requisitos

- JDK 17
- Gradle 8.7
- Android SDK 34
- Android Studio recente ou ambiente Gradle compatível

## Compilar

```bash
gradle :app:testDebugUnitTest
gradle :app:assembleDebug
```

O APK debug será criado em:

```text
app/build/outputs/apk/debug/app-debug.apk
```

Também é possível abrir a pasta no Android Studio e deixar o IDE sincronizar o projeto.

## GitHub Actions

O workflow `.github/workflows/android.yml` executa testes unitários, compila o APK debug e publica-o como artefacto em cada push para `main`/`master`, pull request ou execução manual.

## Arquitetura

```text
Compose UI
    ↓
ViewModel (MVVM)
    ↓
Repository
    ├── Room (histórico)
    └── DataStore (preferências)
```

### Decisões técnicas

- **Room:** histórico estruturado e reativo através de Flow.
- **DataStore:** preferências pequenas e persistentes, como modo de demonstração.
- **Hilt:** dependências fornecidas por módulos e escopo de aplicação.
- **Coroutines/Flow:** operações assíncronas e observação de estado.
- **Gradle Version Catalog:** versões centralizadas para reduzir incompatibilidades.

## Roadmap

1. Fundação e navegação.
2. FEIXE, DENSIDADE, CONTRASTE e ESTRUTURA.
3. FEIXE.PAYLOAD.
4. TRIPLO e RADIOGRAFIA.
5. Integração WireGuard.
6. Monitorização, testes e documentação final.

## Screenshots

Adicionar capturas reais do aplicativo em `docs/screenshots/` depois de executar a primeira build. Não são incluídas imagens fictícias como capturas de uma aplicação já executada.

## Segurança e privacidade

O projeto começa com persistência local. Os testes de rede futuros devem ser limitados a alvos próprios ou autorizados. Resultados simulados devem ser identificados como demonstração.

## Licença

MIT. Consulte `LICENSE`.
