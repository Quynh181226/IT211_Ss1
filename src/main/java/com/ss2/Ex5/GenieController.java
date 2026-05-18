package com.ss2.Ex5;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Random;

@RestController
@RequestMapping("/api/wishes")
public class GenieController {
    private static int wishCnt=0;
    private static final int maxWishCnt = 3;
    private final List<WishHistory> histories=new ArrayList<>();

    //Check Limit
    private void checkWishLimit(){
        if(wishCnt>=maxWishCnt){
            histories.add(new WishHistory("Unknown", "Rejected", "Than den da het luot uoc"));
            throw new BusinessException("Than den da het luot uoc", 403);
        }
    }

    //1. Dieu uoc su nghiep
    @PostMapping("/career")
    public ResponseEntity<?> wishCareer(@RequestBody Map<String, String> wish){
        checkWishLimit();

        String job=wish.get("job");

        if(job==null || job.isEmpty()){
            throw new BusinessException("Ban phai cho than den biet ban muon lam nghe gi", 400);
        }

        if(job.equalsIgnoreCase("Xinhdep")){
            histories.add(new WishHistory("Career", "Rejected", "Uoc xinh dep la khong hop le"));
            throw new BusinessException("Uoc xinh dep la dieu vo nghia vi ban da rat xinh dep roi.\nHay uoc dieu uoc khac than den co the xem xet giup ban", 403);
        }
        wishCnt++;
        histories.add(new WishHistory("Career", "Success", "Da hoan thanh dieu uoc cong viec"));
        return ResponseEntity.ok(Map.of("message", "Dieu uoc thanh cong. Ban se tro thanh: "+job));
    }

    //2. Dieu uoc suc khoe
    @PutMapping("/health")
    public ResponseEntity<?> wishHealth(@RequestBody Map<String, Integer> wish){
        checkWishLimit();
        Integer healthPoint=wish.get("point");

        if(healthPoint==null){
            throw new BusinessException("Thieu chi so suc khoe", 400);
        }

        histories.add(new WishHistory("Health", "Success", "Suc khoe tang len muc: "+healthPoint));
        wishCnt++;

        return ResponseEntity.ok(Map.of("message", "Co the ban dang tran day nang luong"));
    }

    //3. Dieu uoc thong thai
    @GetMapping("/wisdom")
    public ResponseEntity<?> wishWisdom(){
        checkWishLimit();

        String[] advices={"Thong minh tri tue", "Sang suot trong moi tinh huong", "Luon hoc hoi khong ngung"};
        String randomAdvice = advices[new Random().nextInt(advices.length)];

        histories.add(new WishHistory("Wisdom", "Success", "Loi chuc: "+randomAdvice));
        wishCnt++;

        return ResponseEntity.ok(Map.of("wisdom", randomAdvice));
    }

    //Lay lich su
    @GetMapping("/history")
    public List<WishHistory> getWishHistory(){
        return histories;
    }
}