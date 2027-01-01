package br.com.sf.sample

import org.openjdk.jmh.annotations.*
import java.util.concurrent.TimeUnit


@BenchmarkMode(Mode.Throughput)
@State(Scope.Benchmark)
@Fork(value = 1)
@Warmup(iterations = 3, time = 300, timeUnit = TimeUnit.MILLISECONDS)
@Measurement(iterations = 5, time = 300, timeUnit = TimeUnit.MILLISECONDS)
@OutputTimeUnit(TimeUnit.MILLISECONDS)
class FibonacciBenchmark {

    @Param("15", "20", "25", "28", "33")
    private var value = 0

    @Benchmark
    fun iterative(): Long = Fibonacci.iterative(value)

    @Benchmark
    fun tail(): Long = Fibonacci.tail(value)

    @Benchmark
    fun classic(): Long = Fibonacci.classic(value)

}
