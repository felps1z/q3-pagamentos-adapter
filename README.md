# Q3 - Pagamentos: padrao Adapter (MPay -> PPay)

Problema: um site de e-commerce esta anexado ao sistema de pagamento
**MercadoPapo** (objetos `MPay`). O novo fornecedor, **PayPal**, so aceita
objetos `PPay`. Nao se pode alterar as ~100 classes clientes que referenciam
`MPay`, nem o sistema de pagamento de terceiros, nem as interfaces `MPay`/`PPay`.

## Solucao

Padrao **Adapter**: `MPayToPPayAdapter implements PPay` embrulha um `MPay`
e traduz as chamadas entre as duas interfaces incompativeis.

Mapeamento:

| PPay (PayPal)        | MPay (MercadoPapo)            | Ajuste                          |
|----------------------|-------------------------------|---------------------------------|
| `getCustCardNo`      | `getCreditCardNo`             | renomeacao                      |
| `getCardOwnerName`   | `getCustomerName`             | renomeacao                      |
| `getCardExpMonthDate`| `getCardExpMonth` + `getCardExpYear` | combina em `mes/ano`      |
| `getCVVNo` (Integer) | `getCardCVVNo` (Short)        | conversao de tipo               |
| `getTotalAmount`     | `getAmount`                   | renomeacao                      |

Setters de `PPay` delegam para os setters de `MPay`; `setCardExpMonthDate`
separa `mes/ano`; `setCVVNo` converte `Integer`->`Short`.

## Arquivos

- `MPay.java`, `MpayImpl.java`, `PPay.java`: **inalterados**, copiados de `pagamento.zip`.
- `MPayToPPayAdapter.java`: o adaptador.
- `PagamentoDemo.java`: demonstracao; inclui o metodo exigido
  `public static void testPPay(PPay pp)`.

## Como compilar e executar

```sh
mkdir -p out
javac -d out MPay.java MpayImpl.java PPay.java MPayToPPayAdapter.java PagamentoDemo.java
java -cp out PagamentoDemo
```

Saida esperada:

```
Maria Silva
4111111111111111
05/2028
123
199.9
```

## Uso de IA

Ver `AI_USAGE.md` (prompts usados e ajustes), e o historico de commits.
