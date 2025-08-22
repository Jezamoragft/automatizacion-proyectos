package org.example;

import com.intuit.karate.junit5.Karate;

public class KarateRunnerTest

{
    @Karate.Test
    Karate testPosts() {
        return Karate.run("classpath:features/posts.feature")
                .outputCucumberJson(true);
    }
}
