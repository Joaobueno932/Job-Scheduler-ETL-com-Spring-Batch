package com.example.etl.batch;
import org.springframework.batch.item.ItemWriter;
import java.util.List;
public class PersonItemWriter implements ItemWriter<Person> {
    @Override
    public void write(List<? extends Person> items) throws Exception {
        items.forEach(p -> System.out.println("Processed: " + p));
    }
}
