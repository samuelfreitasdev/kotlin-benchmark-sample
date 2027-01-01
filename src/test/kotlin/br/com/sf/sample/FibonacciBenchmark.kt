package br.com.sf.sample

import org.openjdk.jmh.annotations.*
import java.util.concurrent.TimeUnit


@BenchmarkMode(Mode.Throughput)
@State(Scope.Benchmark)
@Fork(value = 1)
@Warmup(iterations = 3, time = 1, timeUnit = TimeUnit.SECONDS)
@Measurement(iterations = 5, time = 1, timeUnit = TimeUnit.SECONDS)
@OutputTimeUnit(TimeUnit.MILLISECONDS)
class FibonacciBenchmark {

    @Param(
        "15", "16", "17", "18", "19", "20", "21",
        "22", "23", "24", "25", "26", "27", "28",
        "33"
    )
    private var value = 0

    @Benchmark
    fun fib(): Long {
        return Fibonacci.memorization(value)
//        return Fibonacci.tail(value)
//        return Fibonacci.classic(value)
    }

}
