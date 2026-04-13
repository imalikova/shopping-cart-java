    public class UsdToPlnExchangeRateService implements ExchangeRateService {

    private final double rate;
        public UsdToPlnExchangeRateService(double rate) {
            this.rate = rate;
        }

        @Override
        public double convertUsdToPln(double usdAmount) {
            return usdAmount * rate;
        }
    }

