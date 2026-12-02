# Fredetendo Ultimate Cloud PC — Android 0.1.0

Protótipo inicial em Java, com interface escura estilo gaming RGB.

## O que esta versão faz
- Mostra o painel inicial do Fredetendo.
- Exibe o estado local de configuração.
- Permite salvar um endereço de servidor como preferência.
- Mostra a qualidade de streaming desejada.
- Apresenta biblioteca e informações do PC virtual.

## O que ainda NÃO faz
- Não cria ou hospeda um PC Windows.
- Não fornece uma GPU virtual.
- Não inicia streaming de jogos ainda.
- Salvar um endereço não estabelece uma conexão.

## Abrir no Android Studio
1. Extraia o ZIP.
2. Abra o Android Studio.
3. Escolha **Open** e selecione a pasta `FredetendoUltimateCloudPC`.
4. Aguarde a sincronização do Gradle.
5. Conecte um Android por USB com depuração ativada ou use um emulador.
6. Pressione **Run**.

## Requisitos
- Android Studio recente.
- JDK 17.
- Android SDK Platform 35.
- Gradle Wrapper pode ser gerado pelo Android Studio na primeira abertura, se solicitado.

## Próxima etapa
Escolher e configurar um servidor Windows real e um protocolo de streaming remoto seguro. O endereço do servidor deve ser fornecido pelo administrador do servidor. Não exponha serviços de controle remoto diretamente à internet.
