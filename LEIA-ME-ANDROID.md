# Folha de Ponto — projeto Android (Play Store)

Este é o projeto Android da **Folha de Ponto**, pronto para gerar o arquivo
**AAB** que a Play Store aceita. Ele mira o **Android 16 (API 36)**, funciona
**sem internet** e **não pede nenhuma permissão** (sem microfone, sem
localização, sem nada): os registros ficam guardados só no aparelho.

- Nome do aplicativo: **Folha de Ponto**
- Identificador (applicationId): `com.folhadeponto.app`
  - Se quiser outro identificador, troque **antes** da primeira publicação.
    Depois de publicar, não dá mais para trocar.
- Versão inicial: `versionCode 1`, `versionName "1.0"`
  (em `android/app/build.gradle`).
  - A cada novo envio para a Play Store, aumente o `versionCode` (2, 3, 4...).

## PDF e cópia dos dados no aplicativo

Na versão de página (GitHub Pages), o botão **Exportar em PDF** e o
**Baixar cópia dos dados** baixam um arquivo pelo navegador. Dentro do
aplicativo Android, a tela é mostrada pela **WebView**, que não baixa
arquivos desse jeito — por isso o projeto já vem adaptado: ao tocar nesses
botões, o aplicativo gera o arquivo e abre a **tela de compartilhar do
Android**, onde a pessoa escolhe onde guardar (Arquivos, Drive etc.) ou
para quem enviar (WhatsApp, e-mail etc.).

Isso ainda **não foi testado num celular de verdade**, então confira no seu
aparelho antes de enviar para o teste fechado:

1. Registre um dia qualquer e toque em **Exportar em PDF**. A tela de
   compartilhar deve abrir com o arquivo `folha-de-ponto-<mês>.pdf`.
2. Toque em **Baixar cópia dos dados**. A mesma tela deve abrir com o
   arquivo `.json` da cópia.
3. Confira também o **Restaurar cópia** (escolher um arquivo guardado).
4. Se algum desses passos não funcionar, me avise antes de publicar — não
   prometa na ficha da loja o que ainda não foi confirmado no aparelho.

O resto (batidas, intervalo, calculadora por hora/diária, valores, resumo)
funciona igual à versão de página.

## O que instalar no Fedora (uma vez só)

1. **Android Studio**: baixe em https://developer.android.com/studio ou use o
   Flatpak `com.google.AndroidStudio`. Abra uma vez e deixe ele baixar o SDK.
2. **Node.js**, se ainda não tiver: `sudo dnf install nodejs`

## Testar no seu celular antes de publicar

1. Descompacte o ZIP e abra o Terminal dentro da pasta `folha-de-ponto-android`.
2. Rode `npm install`, depois `npx cap sync android` e `npx cap open android`.
3. Conecte o celular com a depuração USB ativada e clique no ▶ (Run) do
   Android Studio.
4. Faça o teste do PDF e da cópia dos dados explicado acima: os dois devem abrir a tela de compartilhar do Android.

## Gerar o AAB assinado

1. No Android Studio, menu **Build → Generate Signed App Bundle / APK**.
2. Escolha **Android App Bundle** e clique em **Next**.
3. Em **Key store path**, clique em **Create new...** e crie sua chave de
   assinatura (arquivo `.jks`).
   - Guarde o `.jks` e as senhas em lugar seguro, com cópia de reserva.
   - **Nunca** envie a chave para o GitHub nem para ninguém. Sem ela, você
     não consegue atualizar o aplicativo depois.
   - Se já criou uma chave para o bingo ou o afinador, pode usar a mesma.
4. Escolha a variante **release** e clique em **Create**.
5. O arquivo gerado fica em
   `android/app/build/outputs/bundle/release/app-release.aab`.
   É esse que você envia no Play Console.

## Depois disso, no Play Console

Veja o passo a passo completo no `LEIA-ME-PLAY-STORE.md` do kit
`folha-de-ponto-playstore.zip` (conta de US$ 25, ficha da loja, segurança dos
dados, teste fechado com 12 testadores por 14 dias e pedido de produção).

## Se mudar a folha de ponto depois

O aplicativo usa o arquivo `www/index.html`. Substitua pela versão nova, rode
`npx cap sync android`, aumente o `versionCode` e gere um AAB novo. Atenção:
a cópia que está aqui tem a seção "Instalar no celular" trocada por "Cópia
dos dados", porque dentro do aplicativo da loja não faz sentido pedir para
instalar.
