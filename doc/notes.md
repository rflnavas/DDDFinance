# Practical tips and notes

The aim of this document is to provide some tips, gotchas or any kind of lessons learned while developing this project.

## Interface with default methods vs. Classes.

Prior to JDK 8, interfaces could not have any implementation.
With the default methods, interfaces can provide some kind of base behaviour.
It might be tempting to do something like.

```java
public interface ConversionRateService {
    default Money calculateFromBaseCurrency(Money money, ConversionRate conversionRate) {
        return Money.of(money.getAmount().multiply(conversionRate.getRate()));
    }

    default Money calculateFromQuotedCurrency(Money money, ConversionRate conversionRate) {
        BigDecimal inversedRate = BigDecimal.ONE.divide(conversionRate.getRate(), 4, RoundingMode.HALF_UP);
        return Money.of(money.getAmount().multiply(inversedRate));
    }
}
```
So, there is no need to create a class that implements those methods.
However, you would need to create an instance through an anonymous class which is not very nice.
Hence, you decide to create a concrete class that implements that interface.

```java
public class DefaultConversionRateService implements ConversionRateService {
    @Override
    public Money calculateFromBaseCurrency(Money money, ConversionRate conversionRate) {
        return ConversionRateService.super.calculateFromBaseCurrency(Money.of(money.getAmount()), conversionRate);
    }

    @Override
    public Money calculateFromQuotedCurrency(Money money, ConversionRate conversionRate) {
        return ConversionRateService.super.calculateFromQuotedCurrency(Money.of(money.getAmount()), conversionRate);
    }
}
```

Even though the code is working, there are some flaws in terms of design.
1. Interface has no abstract methods. It is not defining a contract.
2. We are introducing logic in the defaults. They should be implemented in classes/entities/services.
3. In this scenario, this could be designed as a utility class, avoiding the instantiation process.
4. Based on the previous points it is clearly a design smell.

The only reasonable context in which InterfaceName.super.method() could be used is when you override a default method
and you want to call the default implementation as part of your override.
For instance:

```java
@Override
public Money calculateFromBaseCurrency(...) {
    validate(money);
    return ConversionRateService.super.calculateFromBaseCurrency(money, rate);
}
```

In conclusion, you can still stick with the traditional design setting clearer definitions as a result.
If you define an interface, it should give an abstract method at least.
Then, you can optionally provide a default method to provide a base behaviour as you would do in an abstract class.
The only difference is that, unlike abstract classes, it does not have any context of the instance state.

You might think that default interface methods are the alternative of abstract classes but they are not meant to replace them.




