/**
 * Adapter (padrao Adapter): expoe um objeto {@link MPay} (MercadoPapo)
 * atraves da interface {@link PPay} exigida pelo novo fornecedor (PayPal).
 *
 * <p>Nao altera {@link MPay}, {@link PPay}, {@link MpayImpl} nem nenhuma das
 * classes clientes que referenciam MPay; apenas traduz as chamadas entre as
 * duas interfaces incompativeis. O sistema de pagamento de terceiros tambem
 * permanece intacto.</p>
 */
public class MPayToPPayAdapter implements PPay {

    /** Objeto MPay adaptado (lado "adaptado" do padrao). */
    private final MPay mpay;

    public MPayToPPayAdapter(MPay mpay) {
        this.mpay = mpay;
    }

    /** Retorna o objeto {@link MPay} que esta sendo adaptado. */
    public MPay getMPay() {
        return mpay;
    }

    // ---- PPay (alvo) -> MPay (adaptado): getters ----

    @Override
    public String getCustCardNo() {
        return mpay.getCreditCardNo();
    }

    @Override
    public String getCardOwnerName() {
        return mpay.getCustomerName();
    }

    /**
     * PPay usa um unico campo para validade; MPay guarda mes e ano separados.
     * Combina ambos no formato "mes/ano".
     */
    @Override
    public String getCardExpMonthDate() {
        String month = mpay.getCardExpMonth();
        String year = mpay.getCardExpYear();
        if (month == null && year == null) {
            return null;
        }
        if (month == null) {
            return year;
        }
        if (year == null) {
            return month;
        }
        return month + "/" + year;
    }

    /** PPay usa Integer para o CVV; MPay usa Short. Converte o tipo. */
    @Override
    public Integer getCVVNo() {
        Short cvv = mpay.getCardCVVNo();
        return cvv == null ? null : cvv.intValue();
    }

    @Override
    public Double getTotalAmount() {
        return mpay.getAmount();
    }

    // ---- PPay (alvo) -> MPay (adaptado): setters ----

    @Override
    public void setCustCardNo(String custCardNo) {
        mpay.setCreditCardNo(custCardNo);
    }

    @Override
    public void setCardOwnerName(String cardOwnerName) {
        mpay.setCustomerName(cardOwnerName);
    }

    /** Inverso de {@link #getCardExpMonthDate()}: separa "mes/ano". */
    @Override
    public void setCardExpMonthDate(String cardExpMonthDate) {
        if (cardExpMonthDate == null) {
            mpay.setCardExpMonth(null);
            mpay.setCardExpYear(null);
            return;
        }
        String[] parts = cardExpMonthDate.split("/");
        mpay.setCardExpMonth(parts[0].trim());
        if (parts.length > 1) {
            mpay.setCardExpYear(parts[1].trim());
        }
    }

    /** Converte Integer (PPay) para Short (MPay). */
    @Override
    public void setCVVNo(Integer cVVNo) {
        mpay.setCardCVVNo(cVVNo == null ? null : cVVNo.shortValue());
    }

    @Override
    public void setTotalAmount(Double totalAmount) {
        mpay.setAmount(totalAmount);
    }
}
