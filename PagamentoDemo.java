/**
 * Demonstra o funcionamento correto do padrao Adapter:
 * um objeto MPay (MercadoPapo) e exposto como PPay (PayPal) sem alterar
 * nenhuma das interfaces nem as classes clientes que usam MPay.
 */
public class PagamentoDemo {

    public static void main(String[] args) {
        // Codigo existente continua construindo um MPay para o provedor antigo...
        MPay mpay = new MpayImpl();
        mpay.setCreditCardNo("4111111111111111");
        mpay.setCustomerName("Maria Silva");
        mpay.setCardExpMonth("05");
        mpay.setCardExpYear("2028");
        mpay.setCardCVVNo((short) 123);
        mpay.setAmount(199.90);

        // ...e o adaptamos para a interface PPay do novo fornecedor (PayPal),
        // sem tocar em MPay/PPay nem nas 100 classes clientes.
        PPay ppay = new MPayToPPayAdapter(mpay);

        testPPay(ppay);
    }

    public static void testPPay(PPay pp){
        System.out.println(pp.getCardOwnerName());
        System.out.println(pp.getCustCardNo());
        System.out.println(pp.getCardExpMonthDate());
        System.out.println(pp.getCVVNo());
        System.out.println(pp.getTotalAmount());
    }
}
