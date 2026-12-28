package net.gasharaujo.easyvillageraddon;

enum TradeInterest {
    ZERO, REDUCED, VANILLA;

    static java.util.function.Supplier<TradeInterest> config = () -> ZERO;
}
