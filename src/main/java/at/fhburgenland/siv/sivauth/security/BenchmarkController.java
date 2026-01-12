package at.fhburgenland.siv.sivauth.security;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@RestController
public class BenchmarkController {

    private final HashServiceFactory hashServiceFactory;

    public BenchmarkController(HashServiceFactory hashServiceFactory) {
        this.hashServiceFactory = hashServiceFactory;
    }

    @GetMapping("/api/benchmark/hash")
    public Map<String, Object> benchmarkHash(
            @RequestParam HashAlgorithm algorithm,
            @RequestParam(defaultValue = "20") int runs,
            @RequestParam(defaultValue = "secret123") String password
    ) {
        var service = hashServiceFactory.get(algorithm);

        List<Long> times = new ArrayList<>();
        for (int i = 0; i < runs; i++) {
            HashResult r = service.hashWithTiming(password);
            times.add(r.durationMillis());
        }

        long min = times.stream().mapToLong(Long::longValue).min().orElse(0);
        long max = times.stream().mapToLong(Long::longValue).max().orElse(0);
        double avg = times.stream().mapToLong(Long::longValue).average().orElse(0);

        Map<String, Object> out = new LinkedHashMap<>();
        out.put("algorithm", algorithm);
        out.put("runs", runs);
        out.put("minMs", min);
        out.put("avgMs", avg);
        out.put("maxMs", max);
        out.put("timesMs", times);
        return out;
    }
}
