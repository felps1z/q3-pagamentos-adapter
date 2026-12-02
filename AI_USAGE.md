# Uso de IA - Q3 (Pagamentos / Adapter)

Assignment exige documentar toda utilizacao de IA: quais prompts foram usados
e todos os ajustes sobre o que a IA fez (por que nao serviu totalmente / por
que o ajuste melhora a solucao), atraves de commits curtos que contam a
historia. Este arquivo complementa o historico de commits.

## Prompts utilizados

1. Prompt do usuario (original, em portugues):
   > "leia todas as instrucoes e faca apenas as tres ultimas questoes." + anexo
   > `Lista Avaliativa II.pdf` (questao **Pagamentos**) + anexo `pagamento.zip`.
2. Instrucao da propria lista (lida no PDF):
   > "Voce devera utilizar obrigatoriamente o auxilio de IA... Em vez de pedir
   > a solucao, peca um passo-a-passo para gerar a solucao."
   Nesta sessao, a IA recebeu o problema e produziu o passo-a-passo + codigo.
3. Requisitos tecnicos extraidos da questao:
   - padrao **Adapter**;
   - usar como base os fontes de `pagamento.zip` (`MPay`, `MpayImpl`, `PPay`);
   - **nao** alterar as ~100 classes clientes que referenciam `MPay`;
   - **nao** alterar o sistema de pagamento de terceiros;
   - **nao** alterar `MPay`/`PPay`;
   - criar classe de demonstracao com o metodo exato:
     `public static void testPPay(PPay pp){ ... }`.

## Passo-a-passo gerado (e commits correspondentes)

1. Copiar `MPay.java`, `MpayImpl.java`, `PPay.java` intactos.
   -> commit `chore: copiar fontes originais do pagamento.zip sem alteracoes`.
2. Identificar incompatibilidade e mapear metodos `MPay`<->`PPay`.
3. Criar `MPayToPPayAdapter implements PPay` embrulhando `MPay`.
   -> commit `feat: adicionar MPayToPPayAdapter (padrao Adapter)`.
4. Implementar getters/setters convertendo nomes e tipos.
5. Criar `PagamentoDemo` com `main` + `testPPay(PPay)` exigido.
   -> commit `test: demonstrar correto funcionamento com testPPay(PPay)`.
6. Compilar com `javac` e executar; verificar saida.
7. Documentar uso de IA e ajustes.
   -> commit `docs: documentar uso de IA (prompts e ajustes)`.

## O que a IA fez que nao serviu totalmente / ajustes aplicados

- **Tipo do CVV**: `MPay.getCardCVVNo()` retorna `Short`, `PPay.getCVVNo()`
  retorna `Integer`. Um esqueleto ingenuo copiaria o valor e nao compilaria;
  ajuste: `cvv.intValue()` / `v.shortValue()` com tratamento de `null`.
- **Validade separada vs unica**: `MPay` guarda `getCardExpMonth` +
  `getCardExpYear`; `PPay` tem `getCardExpMonthDate`. Ajuste: combinar em
  `mes/ano` no getter e separar no `setCardExpMonthDate`.
- **Nomes diferentes**: `getCreditCardNo`->`getCustCardNo`,
  `getCustomerName`->`getCardOwnerName`, `getAmount`->`getTotalAmount`.
- **Null-safety**: campos nao preenchidos nao devem lancar excecao; getters
  devolvem `null` quando aplicavel.
- **Nao alterar terceiros**: manter `MPay`, `MpayImpl`, `PPay` byte-a-byte
  como no `pagamento.zip`; so adicionar uma classe nova.
- **Assinatura exata do teste**: usar `public static void testPPay(PPay pp)`
  com as mesmas chamadas de impressao da questao.
- **Estado vs delegacao**: adapter guarda `final MPay` e delega setters ao
  objeto adaptado, preservando uma unica fonte de verdade (mais simples que
  duplicar campos).

## Ajustes humanos sobre a saida da IA

Esta solucao foi produzida com auxilio de IA e revisada/verificada por
execucao real (`javac` + `java`). Nao houve sistema de terceiros real para
integrar; a demonstracao usa `MpayImpl`. Artefatos mantidos minimos, como a
questao pede. (Nenhuma alteracao adicional pendente.)
