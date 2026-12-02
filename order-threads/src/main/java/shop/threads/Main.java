package shop.threads;
import shop.processing.*;import shop.storage.OrderStorage;import com.github.javafaker.Faker;import java.util.*;import java.util.concurrent.*;
public class Main {
 public static void main(String[] args) throws Exception {
  Faker faker=new Faker();OrderStorage storage=new OrderStorage();List<OrderProcessor<? extends Product>> processors=new ArrayList<>();
  for(int i=0;i<5;i++){processors.add(new OrderProcessor<>(Electronics.builder().name(faker.commerce().productName()).price(100+i).brand(faker.company().name()).build()));processors.add(new OrderProcessor<>(Clothing.builder().name(faker.commerce().productName()).price(50+i).size("M").build()));}
  try(ExecutorService pool=Executors.newFixedThreadPool(3)){
   List<Future<?>> tasks=new ArrayList<>();for(var processor:processors)tasks.add(pool.submit(()->{try{storage.save(processor.process());}catch(IllegalArgumentException e){System.err.println(e.getMessage());}}));for(var task:tasks)task.get();
  }
  storage.getOrders().stream().map(Product::getName).forEach(System.out::println);System.out.println("Saved orders: "+storage.getOrders().size());
 }
}
