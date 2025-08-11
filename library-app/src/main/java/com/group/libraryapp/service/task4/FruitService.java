package com.group.libraryapp.service.task4;

import com.group.libraryapp.domain.fruit.Fruit;
import com.group.libraryapp.dto.task.request.FruitRequest;
import com.group.libraryapp.dto.task.response.CountResponse;
import com.group.libraryapp.dto.task.response.FruitResponse;
import com.group.libraryapp.dto.task.response.ListResponse;
import com.group.libraryapp.repository.task4.Task4Repository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class FruitService {

    private final Task4Repository task4Repository;

    public FruitService(Task4Repository task4Repository) {
        this.task4Repository = task4Repository;
    }

    public void saveFruit(FruitRequest request) {
        task4Repository.save(new Fruit(request.getName(), request.getWarehousingDate(), request.getPrice()));
    }

    public void updateFruit(FruitRequest request) {
        Fruit fruit = task4Repository.findById(request.getId())
                .orElseThrow(IllegalArgumentException::new);

        //fruit.updateFruitName(request.getId());
        fruit.markAsSold();
        task4Repository.save(fruit);
    }
//
//    public FruitResponse getFruit(String name) {
//        return task4Repository.getFruit(name);
//    }

    public FruitResponse salesFruit(String name) {
        //해당 과일 중 판매된 것들의 합계
        List<Fruit> soldFruits = task4Repository.findByNameAndIsSold(name, true);
        long salesAmount = soldFruits.stream()
                .mapToLong(Fruit::getPrice).sum();

        //해당 과일 중 아직 판매되지 않은 것들의 합계
        List<Fruit> notSoldFruits = task4Repository.findByNameAndIsSold(name, false);
        long notSalesAmount = notSoldFruits.stream()
                .mapToLong(Fruit::getPrice).sum();

        return new FruitResponse(salesAmount, notSalesAmount);
    } // 새로운 객체를 생성해서 return하므로 new를 쓴다!

    public CountResponse countFruit(String name) {
        //데이터베이스에서 해당 이름의 과일 중 isSold=true인 것들을 조회,
        //조회된 리스트의 size()를 반환 (팔린 개수)
        List<Fruit> soldFruits = task4Repository.findByNameAndIsSold(name, true);
        long count = soldFruits.size();
        return new CountResponse(count); // 이미 존재하는 객체(soldFruits)의 메소드를 호출하므로 new X
    }

    public List<ListResponse> listFruit(String option, long price) {
        List<Fruit> fruitList;

        //option에 따른 쿼리 실행
        if ("GTE".equals(option)){
            fruitList = task4Repository.findByPriceGreaterThanEqual(price);
        } else if("LTE".equals(option)){
            fruitList = task4Repository.findByPriceLessThanEqual(price);
        } else {
            throw new IllegalArgumentException("Invalid option");
        }

        // Fruit 리스트를 ListResponse 리스트로 변환
        List<ListResponse> responseList = fruitList.stream()
                .map(fruit -> new ListResponse(
                        fruit.getName(),
                        fruit.getPrice(),
                        fruit.getWarehousingDate()
                )).collect(Collectors.toList());
        return responseList;
    }

}
