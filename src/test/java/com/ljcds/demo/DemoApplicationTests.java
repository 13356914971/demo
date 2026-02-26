package com.ljcds.demo;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.ljcds.demo.entity.*;
import com.ljcds.demo.service.DemoService;
import com.ljcds.demo.utils.CorrectCamelCaseConverter;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections.CollectionUtils;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.web.client.RestTemplate;

import java.beans.BeanInfo;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


@Slf4j
@SpringBootTest
class DemoApplicationTests {
    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private DemoService demoService;


    private static final List<Integer> billTypeDj;//到家账单

    static {
        ArrayList<Integer> tempList = new ArrayList<>();
        tempList.add(1);
        tempList.add(2);
        tempList.add(3);
        // 将可变列表包装为不可变列表
        billTypeDj = Collections.unmodifiableList(tempList);
    }

    @Test
    void contextLoads() {
//        System.out.println(billTypeDj);
//        String s = "1+2+3";
//
//        String[] split = s.split("[+]");
//        System.out.println(split[0]);
//        System.out.println(split[1]);
//        System.out.println(split[2]);

//        List<Demo> list=new ArrayList<>();
//        Demo demo=new Demo();
//        demo.setName("姓名");
//        list.add(demo);
//
//        List<Demo> list1=new ArrayList<>();
//        BeanUtil.copyProperties(list,list1);
//        System.out.println(list1);

//        Demo demo=new Demo();
//        demo.setPhone("123");
//        Set<ConstraintViolation<Demo>> validate = Validation.buildDefaultValidatorFactory().getValidator().validate(demo);
//        if (!validate.isEmpty()){
//            System.out.println(validate.iterator().next().getMessage());
//        }

//        JSONObject jsonObject=new JSONObject();
//        jsonObject.put("name","孙雨浓");
//
//        System.out.println(jsonObject.getString("1"));

//        BigDecimal number1 = new BigDecimal("8.8");
//        BigDecimal number2 = new BigDecimal("0");
//
//        int result1 = number1.compareTo(BigDecimal.ZERO);
//        int result2 = number2.compareTo(BigDecimal.ZERO);
//        System.out.println(result1);
//        System.out.println(result2);

//        BigDecimal x=new BigDecimal("8.854");
//        System.out.println(x.setScale(2, BigDecimal.ROUND_HALF_UP));

//        List<Long> list=new ArrayList<>();
//        list.add(13356914971L);
//        System.out.println(list);
//
//        String s = "13356914971";
//        System.out.println(list.contains(Long.parseLong(s)));

//        BitSet bs = new BitSet(10);
//        bs.set(1);
//        bs.set(2);
//        bs.set(5);
//        System.out.println(bs.get(2));//true
//        System.out.println(bs.get(1));//true
//        System.out.println(bs.get(3));//false，不存在
//        System.out.println(bs.get(5));//true
//        //返回bitSet中已存入的数量
//        System.out.println(bs.cardinality());//3
//        //逻辑位数
//        System.out.println(bs.length());//6
//        //实际位数
//        System.out.println(bs.size());//64  最低长度为一个long
//        System.out.println(bs.toString());//{1, 2, 5}
//
//        BitSet bs2 = new BitSet();
//        bs2.set(1);
//        bs2.set(2);
//        bs2.set(6);
//        System.out.println(bs2);//{1, 2, 6}
//        //取交集，两者都有的才保留
//        bs.and(bs2);
//        System.out.println(bs);//{1, 2}
//        //取并集，把两者所有的都保留
//        bs.or(bs2);
//        System.out.println(bs);//{1, 2, 6}

//        Integer a=1;
//        if (a==1){
//            System.out.println("1");
//        }else {
//            System.out.println("2");
//        }

//        // 获取当前日期
//        LocalDate currentDate = LocalDate.now();
//
//        // 提取日期的日部分
//        int dayOfMonth = currentDate.getDayOfMonth();
//
//        System.out.println("当前日期的日部分：" + dayOfMonth);

//        List<MyObject> originalList = new ArrayList<>();
//        originalList.add(new MyObject("A"));
//        originalList.add(new MyObject("B"));
//        originalList.add(new MyObject("A"));
//        originalList.add(new MyObject("C"));
//        originalList.add(new MyObject("B"));
//        originalList.add(new MyObject("D"));
//        originalList.add(new MyObject("B"));
//        originalList.add(new MyObject("F"));
//        originalList.add(new MyObject("F"));
//        originalList.add(new MyObject("F"));
//
//        List<List<MyObject>> resultLists = new ArrayList<>();
//        List<MyObject> currentList = null;
//        Set<String> currentSet = null;
//
//        for (MyObject obj : originalList) {
//            if (currentList == null || currentSet.contains(obj.getFieldToSplit())) {
//                if (currentList!= null) {
//                    resultLists.add(currentList);
//                }
//                currentList = new ArrayList<>();
//                currentSet = new HashSet<>();
//            }
//            if (!currentSet.contains(obj.getFieldToSplit())) {
//                currentList.add(obj);
//                currentSet.add(obj.getFieldToSplit());
//            }
//        }
//
//        if (currentList!= null &&!currentList.isEmpty()) {
//            resultLists.add(currentList);
//        }
//
//        for (int i = 0; i < resultLists.size(); i++) {
//            System.out.println("List " + (i + 1));
//            for (MyObject item : resultLists.get(i)) {
//                System.out.println("  Field: " + item.getFieldToSplit());
//            }
//        }
//        JSONObject jsonObject = new JSONObject();
//        jsonObject.put("local_date_time", "2024-09-07 00:00:00");
//
//        Demo person = jsonObject.toJavaObject(new TypeReference<Demo>() {
//        });
//        System.out.println(person);

//        List<Demo> list = new ArrayList<>();
//
//        Demo demo = new Demo();
//        demo.setName("1");
//        list.add(demo);
//
//        System.out.println(JSONUtil.parseArray(JSON.toJSONString(list)));

//        String s = "123456";
//        System.out.println(s.replace("1",""));

//        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//
//
//        Date date = new Date();
//        System.out.println("开始时间：" + sdf.format(date));
//
//        for (int i = 0; i < 20; i++) {
//            demoService.performTaskWithPool();
//
////            log.info("单线程执行");
////            for (int x = 0; x < 900000000; x++) {
////                if (x % 10 == 0) {
////                    x = x + 2;
////                }
////            }
//        }
//
//        // 耗时任务逻辑
//        System.out.println("自定义线程池执行任务完成");
//
//        Date date1 = new Date();
//        System.out.println("结束时间：" + sdf.format(date1));

//        String[] strArray = {"Hello", "World", "!"};
//        String result = String.join("|||", strArray);
//        System.out.println(result);

//        String str = "123";
//
//        System.out.println(str.charAt(str.length() - 1));


//        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
//        numbers.stream().forEach(number -> {
//            if (number == 3) {
//                // 模拟跳过本次循环
//                return;
//            }
//            System.out.println(number);
//        });


//        int year = LocalDate.now().getYear();
//        int month = LocalDate.now().getMonthValue();
//        // 获取指定月份的最后一天
//        LocalDate lastDayOfMonth = LocalDate.of(year, month, 1).with(java.time.temporal.TemporalAdjusters.lastDayOfMonth());
//
//        // 获取最后一天的最后一秒
//        LocalDateTime lastSecondOfMonth = lastDayOfMonth.atTime(LocalTime.MAX);
//
//        // 格式化输出
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
//        String formattedDateTime = lastSecondOfMonth.format(formatter);
//
//        // 打印结果
//        System.out.println(formattedDateTime);


//        System.out.println(LocalDate.now().getDayOfMonth());

//        BigDecimal bigDecimal = new BigDecimal(0);
//
//        BigDecimal bigDecimal2 = new BigDecimal(0);
//
//        System.out.println(bigDecimal.compareTo(bigDecimal2));

//        List<BigDecimal> refundItemList =new ArrayList<>();
//        refundItemList.add(new BigDecimal(1));
//        refundItemList.add(new BigDecimal(2));
//
//        BigDecimal refundAmount = BigDecimal.ZERO;
//        if (refundItemList.size() > 0) {
//            for (BigDecimal refAmount:refundItemList) {
//                refundAmount=refundAmount.add(refAmount);
//            }
//        }
//        System.out.println(refundAmount);


//        System.out.println(isDateInRange("2024-11-19", "2024-11-20", "2024-11-20"));

//        JSONObject jsonObject = new JSONObject();
//        jsonObject.put("statusId", "32000");
//
//        int x=32000;
//
//        if (jsonObject.containsKey("statusId")) {
//            Integer statusId = Integer.parseInt(jsonObject.getString("statusId"));
//            if (statusId == x) {
//                System.out.println("123");
//            }
//        }


        // 定义起始日期和结束日期的字符串格式
//        String startDateStr = "20241125";
//        String endDateStr = "20241129";
//
//        // 定义日期格式化器
//        DateTimeFormatter formatter = DateTimeFormatter.BASIC_ISO_DATE;
//
//        // 将字符串解析为LocalDate对象
//        LocalDate startDate = LocalDate.parse(startDateStr, formatter);
//        LocalDate endDate = LocalDate.parse(endDateStr, formatter);
//
//        // 用于存储生成的日期序列的列表
//        List<LocalDate> dateList = new ArrayList<>();
//
//        // 循环生成日期序列
//        LocalDate currentDate = startDate;
//        while (!currentDate.isAfter(endDate)) {
//            dateList.add(currentDate);
//            currentDate = currentDate.plusDays(1);
//        }
//
//        // 输出日期序列
//        for (LocalDate date : dateList) {
//            String format = date.format(formatter);
//            String s = HttpUtils.sendGetRequest("https://it.ljcds.com.cn/mttccf/isv/billDownload?channel=wx&billDate=" + format);
//        }

//        List<Demo> list=new ArrayList<>();
//        Demo demo=new Demo();
//        demo.setName("1");
//        demo.setPhone("1");
//        demo.setSex("1");
//
//        Demo demo1=new Demo();
//        demo1.setName("1");
//        demo1.setPhone("1");
//        demo1.setSex("2");
//
//
//        Demo demo2=new Demo();
//        demo2.setName("1");
//        demo2.setPhone("2");
//        demo2.setSex("3");
//
//        list.add(demo);
//        list.add(demo1);
//        list.add(demo2);
//
//        //根据分享id、点击openid去重获取总点击数
//        Map<String, Demo> distinctMap = list.stream()
//                .collect(Collectors.toMap(
//                        e -> e.getName() + e.getPhone(),
//                        Function.identity(),
//                        (existing, replacement) -> existing
//                ));
//
//        System.out.println(distinctMap);
//        System.out.println(distinctMap.size());


//        List<AbnormalMember> abnormalMembers = new ArrayList<>();
//        List<AbnormalMember> abnormalMembers1 = new ArrayList<>();
//
//        AbnormalMember abnormalMembe1=new AbnormalMember();
//        abnormalMembe1.setCType("VIP卡 V4");
//        AbnormalMember abnormalMembe2=new AbnormalMember();
//        abnormalMembe2.setCType("VIP卡 V3");
//        AbnormalMember abnormalMembe3=new AbnormalMember();
//        abnormalMembe3.setCType("VIP卡 V5");
//        AbnormalMember abnormalMembe4=new AbnormalMember();
//        abnormalMembe4.setCType("VIP卡 V5");
//        abnormalMembers1.add(abnormalMembe1);
//        abnormalMembers1.add(abnormalMembe2);
//        abnormalMembers1.add(abnormalMembe3);
//        abnormalMembers1.add(abnormalMembe4);
//        if (abnormalMembers1.size() > 0) {
//            Map<String, Integer> map = new HashMap<>();
//            for (AbnormalMember abnormalMember : abnormalMembers1) {
//                if (!map.containsKey(abnormalMember.getCType())) {
//                    map.put(abnormalMember.getCType(), 1);
//                } else {
//                    map.put(abnormalMember.getCType(), map.get(abnormalMember.getCType()) + 1);
//                }
//            }
//            // 将Map的键值对转换为List
//            List<Map.Entry<String, Integer>> entryList = new ArrayList<>(map.entrySet());
//            // 使用Comparator进行排序
//            entryList.sort(Comparator.comparing(entry -> extractNumber(entry.getKey())));
//            // 遍历排序后的List并输出结果
//            for (Map.Entry<String, Integer> entry : entryList) {
//                AbnormalMember abnormalMember = new AbnormalMember();
//                abnormalMember.setCType(entry.getKey());
//                abnormalMember.setAbnormalQty(entry.getValue());
//                abnormalMembers.add(abnormalMember);
//            }
//        }
//        System.out.println(abnormalMembers);


        // 假设我们想要获取某个动态月份的第一天和最后一天
//        int year = 2024;
//        int month = 12; // 12月
//
//        // 使用YearMonth类来获取指定年月的第一天和最后一天
//        YearMonth yearMonth = YearMonth.of(year, month);
//
//        // 获取该月的第一天
//        LocalDate firstDay = yearMonth.atDay(1);
//        // 获取该月的最后一天
//        LocalDate lastDay = yearMonth.atEndOfMonth();
//
//        // 将LocalDate转换为LocalDateTime，以便添加时间信息
//        LocalDateTime startDateTime = firstDay.atStartOfDay();
//        LocalDateTime endDateTime = lastDay.atTime(23, 59, 59, 999999999);
//
//        // 打印结果
//        System.out.println("Start DateTime: " + startDateTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));
//        System.out.println("End DateTime: " + endDateTime.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));

//        System.out.println(Math.toIntExact(System.currentTimeMillis() / 1000));


//        String startDateStr = "2023-10-01";
//        String endDateStr = "2024-12-31";
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
//        LocalDate startDate = LocalDate.parse(startDateStr, formatter);
//        LocalDate endDate = LocalDate.parse(endDateStr, formatter);
//        List<String> monthsInYYMM = new ArrayList<>();
//
//        while (!startDate.isAfter(endDate)) {
//            String formattedMonth = startDate.format(DateTimeFormatter.ofPattern("yyMM"));
//            monthsInYYMM.add(formattedMonth);
//            startDate = startDate.plusMonths(1); // 增加一个月
//        }
//
//        // 打印结果
//        for (String month : monthsInYYMM) {
//            System.out.println(month);
//        }

//        System.out.println(new Date(1733927800000L));


        // 已知总价，使用BigDecimal进行赋值并设置精度
//        BigDecimal totalPrice = new BigDecimal("1287");
//        // 已知运费
//        BigDecimal freight = new BigDecimal("10");
//        // 增值税税率
//        BigDecimal vatRate = new BigDecimal("0.13");
//        // 关税税率
//        BigDecimal tariffRate = new BigDecimal("0");
//        // 消费税税率
//        BigDecimal consumptionTaxRate = new BigDecimal("0");
//        // 设售价为未知数x，先设售价为初始值（这里可以先设为总价，后续会逐步修正）
//        BigDecimal sellingPrice = totalPrice;
//        // 设置一个可接受的误差范围，用于判断计算结果是否足够接近给定总价
//        BigDecimal error = new BigDecimal("0.0001");
//        // 通过循环不断调整售价，直到满足总价的条件
//        while (true) {
//            // 计算完税价（按照公式：完税价 = 售价 + 运费）
//            BigDecimal dutyPaidPrice = sellingPrice.add(freight);
//            // 计算关税（按照公式：关税 = 完税价 * 关税税率）
//            BigDecimal tariff = dutyPaidPrice.multiply(tariffRate);
//            // 计算消费税（按照公式：消费税 = (完税价 + 关税) * 消费税税率 / (1 - 消费税税率)）
//            BigDecimal consumptionTax = dutyPaidPrice.add(tariff)
//                    .multiply(consumptionTaxRate)
//                    .divide(new BigDecimal("1").subtract(consumptionTaxRate), 10, BigDecimal.ROUND_HALF_UP);
//            // 计算增值税（按照公式：增值税 = (完税价 + 关税 + 消费税) * 增值税率 * 0.7）
//            BigDecimal valueAddedTax = dutyPaidPrice.add(tariff).add(consumptionTax)
//                    .multiply(vatRate).multiply(new BigDecimal("0.7"));
//            // 计算最终消费税（按照公式：最终消费税 = 消费税 * 0.7）
//            BigDecimal finalConsumptionTax = consumptionTax.multiply(new BigDecimal("0.7"));
//            // 计算综合税（按照公式：综合税 = (关税 + 最终消费税 + 增值税)）
//            BigDecimal comprehensiveTax = tariff.add(finalConsumptionTax).add(valueAddedTax);
//            // 根据总价 = 售价 + 综合税 + 运费 的公式，计算当前售价下的总价计算结果与已知总价的差值绝对值
//            BigDecimal diff = totalPrice.subtract(sellingPrice.add(comprehensiveTax).add(freight)).abs();
//            // 判断差值绝对值是否在误差范围内，如果在则说明找到了合适的售价，退出循环
//            if (diff.compareTo(error) <= 0) {
//                break;
//            }
//            // 如果不在误差范围内，更新售价，继续下一轮循环计算
//            sellingPrice = totalPrice.subtract(comprehensiveTax).subtract(freight);
//        }
//        // 设置保留两位小数的舍入模式为四舍五入
//        sellingPrice = sellingPrice.setScale(2, BigDecimal.ROUND_HALF_UP);
//        System.out.println("售价为: " + sellingPrice);


//        BigDecimal num1 = new BigDecimal("1");
//        BigDecimal num2 = new BigDecimal("3");
//        BigDecimal result = num1.divide(num2,10, BigDecimal.ROUND_HALF_UP);
//        // 这里没有正确处理setScale返回的新对象
//        System.out.println(result.setScale(2, BigDecimal.ROUND_HALF_UP));

//        BigDecimal totalPrice = new BigDecimal("1287");
//        BigDecimal freight = new BigDecimal("10");
//        BigDecimal vatRate = new BigDecimal("0.13");
//        BigDecimal tariffRate = new BigDecimal("0");
//        BigDecimal consumptionTaxRate = new BigDecimal("0");
//        BigDecimal error = new BigDecimal("0.0001");
//
//        BigDecimal sellingPrice = totalPrice;
//
//        while (true) {
//            // 提取公共部分：完税价
//            BigDecimal dutyPaidPrice = sellingPrice.add(freight);
//
//            // 计算关税、消费税、增值税、最终消费税、综合税（合并一些步骤）
//            BigDecimal tariff = dutyPaidPrice.multiply(tariffRate);
//            BigDecimal temp = dutyPaidPrice.add(tariff);
//            BigDecimal consumptionTax = temp.multiply(consumptionTaxRate)
//                    .divide(new BigDecimal("1").subtract(consumptionTaxRate), 10, BigDecimal.ROUND_HALF_UP);
//            BigDecimal finalConsumptionTax = consumptionTax.multiply(new BigDecimal("0.7"));
//            BigDecimal valueAddedTax = (temp.add(consumptionTax))
//                    .multiply(vatRate).multiply(new BigDecimal("0.7"));
//            BigDecimal comprehensiveTax = tariff.add(finalConsumptionTax).add(valueAddedTax);
//
//            // 计算差值绝对值并判断是否满足条件
//            BigDecimal diff = totalPrice.subtract(sellingPrice.add(comprehensiveTax).add(freight)).abs();
//            if (diff.compareTo(error) <= 0) {
//                break;
//            }
//            // 更新售价
//            sellingPrice = totalPrice.subtract(comprehensiveTax).subtract(freight);
//        }
//        // 设置保留小数位数并输出结果
//        sellingPrice = sellingPrice.setScale(2, BigDecimal.ROUND_HALF_UP);
//        System.out.println("售价为: " + sellingPrice);


//        double num1 = 5.0;
//        double num2 = 0.0;
//        System.out.println(num1 / num2);
//
//        double num3 = -5.0;
//        System.out.println(num3 / num2);
//
//        double num4 = 0.0;
//        System.out.println(num4 / num2);
//
//        int num5 = 5;
//        int num6 = 0;
//        System.out.println(num5 / num6); // 这里会抛出ArithmeticException异常

        // 创建一个 EnumMap
//        EnumMap<Day, String> activityMap = new EnumMap<>(Day.class);
//
//        // 存储键值对
//        activityMap.put(Day.MONDAY, "Work");
//        activityMap.put(Day.TUESDAY, "Work");
//        activityMap.put(Day.WEDNESDAY, "Work");
//        activityMap.put(Day.THURSDAY, "Work");
//        activityMap.put(Day.FRIDAY, "Work");
//        activityMap.put(Day.SATURDAY, "Relax");
//        activityMap.put(Day.SUNDAY, "Relax");
//
//        // 获取元素
//        System.out.println(activityMap.get(Day.MONDAY));  // 输出: Work
//
//        // 遍历元素
//        for (Map.Entry<Day, String> entry : activityMap.entrySet()) {
//            System.out.println(entry.getKey() + ": " + entry.getValue());
//        }


        // 创建一个 AtomicInteger
//        AtomicInteger atomicInteger = new AtomicInteger(0);
//
//        // 创建多个线程进行自增操作
//        Runnable incrementTask = () -> {
//            for (int i = 0; i < 1000; i++) {
//                atomicInteger.incrementAndGet();
//            }
//        };
//
//        Thread thread1 = new Thread(incrementTask);
//        Thread thread2 = new Thread(incrementTask);
//        thread1.start();
//        thread2.start();
//        try {
//            thread1.join();
//            thread2.join();
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
//        // 输出最终结果
//        System.out.println("AtomicInteger 最终值: " + atomicInteger.get());


        // 创建一个 AtomicIntegerArray
//        AtomicIntegerArray atomicArray = new AtomicIntegerArray(10);
//
//        // 创建多个线程进行操作
//        Runnable incrementTask = () -> {
//            for (int i = 0; i < atomicArray.length(); i++) {
//                atomicArray.getAndIncrement(i);
//            }
//        };
//
//        Thread thread1 = new Thread(incrementTask);
//        Thread thread2 = new Thread(incrementTask);
//        thread1.start();
//        thread2.start();
//        try {
//            thread1.join();
//            thread2.join();
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
//        // 输出最终结果
//        for (int i = 0; i < atomicArray.length(); i++) {
//            System.out.println("AtomicIntegerArray 元素 " + i + ": " + atomicArray.get(i));
//        }


//        Account account = new Account(100);
//        AtomicIntegerFieldUpdater<Account> updater = AtomicIntegerFieldUpdater.newUpdater(Account.class, "balance");
//        updater.addAndGet(account, 50);
//        System.out.println("更新后的余额: " + account.balance);


//        Integer i1 = 100;
//        Integer i2 = 100;
//        Integer i3 = 200;
//        Integer i4 = 200;

//        System.out.println(i1 == i2); // true
//        System.out.println(i3 == i4); // false


//        // 创建一个包含多个元素的 Flux
//        Flux<String> flux = Flux.just("apple", "banana", "cherry");
//
//        // 订阅 Flux 并处理元素
//        flux.subscribe(
//                element -> System.out.println("Received: " + element),
//                error -> System.err.println("Error: " + error),
//                () -> System.out.println("Completed")
//        );
//
//
//
//        // 创建一个包含单个元素的 Mono
//        Mono<String> mono = Mono.just("hello");
//
//        // 订阅 Mono 并处理元素
//        mono.subscribe(
//                element -> System.out.println("Received: " + element),
//                error -> System.err.println("Error: " + error),
//                () -> System.out.println("Completed")
//        );


        //获取当前日期的所对应的查询是否可提现条件的开始时间及结束时间
        // 手动设置日期为 2024 年 6 月 13 日
//        int year = 2025;
//        int month = 2; // 月份是从 1 开始计数的，即 1 代表一月，2 代表二月，以此类推
//        int day = 1;
//        LocalDate today = LocalDate.of(year, month, day);
//
//
//        // 获取本月的第二天
//        LocalDate secondDayOfMonth = YearMonth.from(today).atDay(1).plusDays(1);
//        // 检查当前日期是否在本月的2号之前
//        boolean isBeforeSecondDay = today.isBefore(secondDayOfMonth);
//
//        // 输出结果
//        System.out.println("当前日期是否在本月2号之前: " + isBeforeSecondDay);


        //获取当前日期的所对应的查询是否可提现条件的开始时间及结束时间
//        LocalDate today = LocalDate.now();
//        // 获取本月的第二天
//        LocalDate secondDayOfMonth = YearMonth.from(today).atDay(1).plusDays(1);
//        // 检查当前日期是否在本月的2号之前
//        boolean isBeforeSecondDay = today.isBefore(secondDayOfMonth);
//
//        String startDate = null;
//        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
//
//        // 获取当前时间
//        LocalTime nowTime = LocalTime.now();
//        LocalDateTime nowDateTime = LocalDateTime.of(today, nowTime);
//        String endDate = nowDateTime.format(formatter);
//        if (isBeforeSecondDay) {//获取上月一日0点0时0分
//            // 获取上月第一天
//            LocalDate firstDayOfLastMonth = today.minusMonths(1).withDayOfMonth(1);
//            // 将 LocalDate 转换为 LocalDateTime，设置时间为 0 时 0 分 0 秒
//            LocalDateTime startOfLastMonth = firstDayOfLastMonth.atStartOfDay();
//            startDate = startOfLastMonth.format(formatter);
//        } else {//获取本月二日0点0时0分
//            LocalTime midnightStart = LocalTime.MIDNIGHT;
//            LocalDateTime startOfSecondDayDateTime = LocalDateTime.of(secondDayOfMonth, midnightStart);
//            startDate = startOfSecondDayDateTime.format(formatter);
//        }
//        System.out.println(startDate);
//        System.out.println(endDate);

//        YbBill ybBill=new YbBill();
//        if (Objects.nonNull(ybBill)){
//            System.out.println(1);
//        }


//        String skuCode = "377696*10";
//        // 定义正则表达式，匹配数字和星号
//        String regex = "[0-9*;]+";
//        Pattern pattern = Pattern.compile(regex);
//        Matcher matcher = pattern.matcher(skuCode);
//        // 判断匹配结果并显示提示信息
//        if (!matcher.matches()) {
//            throw new RuntimeException("规格编码不符合要求！");
//        }

//        String phoneNumber = "133****4971";
//
//        String phoneNumber2 = "13356914971";

//        if (StringUtils.isBlank(phoneNumber)) {
//            System.out.println(false);
//        }
//        // 检查字符串长度是否为11位
//        if (phoneNumber.length() != 11) {
//            System.out.println(false);
//        }
        // 使用正则表达式检查字符串是否只包含星号和数字
//        String regex = "^(?=.*[0-9])(?=.*\\*)[0-9*]+$";
//        System.out.println(phoneNumber.matches(regex));
//
//        System.out.println(phoneNumber2.matches(regex));

        // 创建一个 JSONObject 并添加数据
//        JSONObject obj = new JSONObject();
//        obj.put("DeclareOrderNos", new String[]{"1959058779358101504"});
//        obj.put("OrderStatus", "发货中");
//
//        // 将 JSONObject 转换为 JSON 字符串
//        String jsonString = obj.toString();
//
//        // 输出 JSON 字符串
//        System.out.println(jsonString);
//
//        String s="{\"DeclareOrderNos\":[\"1959058779358101504\"],\"OrderStatus\":\"发货中\"}";

//
//        String param = "2025-09-19,2025-12-16";
//
//        /* 1. 必填校验 */
//        if (StringUtils.isBlank(param) || !param.contains(",")) {
//            log.info("\"【失败】必须传入参数，格式：yyyy-MM-dd,yyyy-MM-dd\"");
//            return;
//        }
//
//        /* 2. 解析起止日期 */
//        LocalDate startDate, endDate;
//        try {
//            String[] arr = param.split(",");
//            startDate = LocalDate.parse(arr[0].trim());
//            endDate = LocalDate.parse(arr[1].trim());
//        } catch (Exception e) {
//            log.info("【失败】日期格式错误，正确格式：yyyy-MM-dd,yyyy-MM-dd");
//            return;
//        }
//
//        if (startDate.isAfter(endDate)) {
//            log.info("【失败】开始日期不能晚于结束日期");
//            return;
//        }
//
//
//        /* 4. 按日期循环拉账单 */
//        for (LocalDate d = startDate; !d.isAfter(endDate); d = d.plusDays(1)) {
//            try {
//                log.info(String.format("饿了么开始拉取账单---->, 日期 %s", d));
//
//            } catch (Exception e) {
//                log.info(d + "拉取账单失败");
//            }
//        }
//        log.info("饿了么拉取账单---->完成");


//        System.out.println(LocalDate.now().minusDays(3));


//        System.out.println(LocalDate.now());


//        LocalTime now = LocalTime.now();          // 当前时分秒
//        boolean inRange = !now.isBefore(LocalTime.of(20, 0))  // 20:00 及以后
//                && now.isBefore(LocalTime.of(21, 0));  // 21:00 之前
//        System.out.println("现在是否 20:00-21:00 之间？ " + inRange);

//        String str="孙雨浓，，，，xxx";
//
//        System.out.println(str.codePointCount(0, str.length()));;


        String str = "{\n" +
                "    \"code\": 0,\n" +
                "    \"data\": {\n" +
                "            \"PERIOD_MONTH\": \"202601\",\n" +
                "            \"M_CORR_RATE\": \"19.57%\",\n" +
                "  \"day\":[\n" +
                "        {\n" +
                "            \"PERIOD_DATE\": \"2025-12-30 00:00:00\",\n" +
                "            \"D_CORR_RATE\": \"17.65%\"\n" +
                "        },\n" +
                "        {\n" +
                "            \"PERIOD_DATE\": \"2026-01-01 00:00:00\",\n" +
                "            \"D_CORR_RATE\": \"20%\"\n" +
                "        },\n" +
                "        {\n" +
                "            \"PERIOD_DATE\": \"2026-01-02 00:00:00\",\n" +
                "            \"D_CORR_RATE\": \"16.67%\"\n" +
                "        },\n" +
                "        {\n" +
                "            \"PERIOD_DATE\": \"2026-01-03 00:00:00\",\n" +
                "            \"D_CORR_RATE\": \"21.43%\"\n" +
                "        },\n" +
                "        {\n" +
                "            \"PERIOD_DATE\": \"2026-01-04 00:00:00\",\n" +
                "            \"D_CORR_RATE\": \"21.43%\"\n" +
                "        },\n" +
                "        {\n" +
                "            \"PERIOD_DATE\": \"2026-01-05 00:00:00\",\n" +
                "            \"D_CORR_RATE\": \"21.43%\"\n" +
                "        },\n" +
                "        {\n" +
                "            \"PERIOD_DATE\": \"2026-01-06 00:00:00\",\n" +
                "            \"D_CORR_RATE\": \"17.65%\"\n" +
                "        }\n" +
                "    ]}\n" +
                "}";

        String result = CorrectCamelCaseConverter.convertToCamelCase(str);
        System.out.println(result);
    }

    private static int extractNumber(String str) {
        // 从字符串中提取数字部分
        int startIndex = str.lastIndexOf("V") + 1;
        return Integer.parseInt(str.substring(startIndex));
    }

    /**
     * 指定日期是否在开始、结束时间内
     *
     * @param targetDate
     * @param startDate
     * @param endDate
     * @return
     */
    public static boolean isDateInRange(String targetDate, String startDate, String endDate) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        LocalDate target = LocalDate.parse(targetDate, formatter);
        LocalDate start = LocalDate.parse(startDate, formatter);
        LocalDate end = LocalDate.parse(endDate, formatter);
        return !target.isBefore(start) && !target.isAfter(end);
    }

    @Test
    void test() throws IOException {
//        List<Demo> lists=new ArrayList<>();
//
//        List<Demo> list=new ArrayList<>();
//
//        Demo demo=new Demo();
//        demo.setName("xsx");
//        demo.setPhone("546");
//        demo.setSex("57");
//        list.add(demo);
//
//        demo.setJson(JSONArray.parseArray(JSON.toJSONString(list)));
//
//
//
//
//
//
//        lists.add(demo);
//
//        System.out.println(JSONArray.parseArray(JSON.toJSONString(lists)));


//        Demo demo=new Demo();
//        demo.setPhone("111");
//
//        Demo demo1=new Demo();
//        demo1.setName("xxx");
//
//        Demo demo2=new Demo();
//        try {
//            merge(demo,demo1);
//            merge(demo2,demo);
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//        System.out.println(demo);
//        System.out.println(demo1);
//        System.out.println(demo2);

//
//        JSONObject jsonObject = new JSONObject();
//        jsonObject.put("result", "{\"pageNo\":1,\"totalPage\":1,\"maxPageSize\":100,\"pageSize\":20,\"page\":1,\"totalCount\":1,\"resultList\":[{\"deliveryManPhone\":\"17763259440\",\"orderType\":10000,\"srcOrderType\":2,\"appVersion\":\"RN\",\"industryTag\":5,\"orderDynamicFreightMoney\":0,\"orderTotalMoney\":2150,\"orderId\":2319644999000093,\"orderJdSendpay\":\"{\"packageFeeCollector\":1,\"orderAddTimeFreightMoney\":200,\"stationCarriNo\":9966}\",\"discount\":[{\"discountName\":\"满9元享特惠\",\"discountDetailType\":2201,\"discountCode\":\"1713\",\"orderShareRatioData\":\"venderShareProportion=0&platShareProportion=100&venderPayMoney=0&platPayMoney=200&promotionId=1713\",\"discountPrice\":200,\"discountType\":3,\"skuIds\":\"2029946321\"}],\"grabTime\":\"2023-08-16 09:00:38\",\"tips\":0,\"deliveryDelayAgreed\":0,\"buyerCity\":\"1042\",\"yn\":false,\"orderInvoiceOpenMark\":2,\"grabMark\":5,\"adjustCount\":0,\"cancelDeadline\":\"2023-08-16 09:23:52\",\"buyerCoordType\":2,\"srcPlatId\":4,\"deliveryCarrierName\":\"达达专送\",\"localDeliveryMoney\":0,\"produceStationName\":\"立健药店新桥店\",\"cartId\":\"221.0.91.135\",\"srcInnerType\":0,\"packagingMoney\":50,\"orderBaseFreightMoney\":400,\"orderCancelTime\":\"2023-08-16 09:23:57\",\"venderProcessResult\":\"2\",\"cancelOperator\":\"JD_9246d5fef2f7000\",\"buyerFullAddress\":\"订单完结5小时后，隐藏顾客地址。\",\"isJDGetCash\":true,\"orderDistanceStepFreight\":0,\"buyerPoi\":\"新桥文化广场\",\"middleNumBindingTime\":\"2023-08-19 09:53:00\",\"buyerTelephone\":\"15501095071,2705\",\"venderBalanceDeductMoney\":0,\"buyerLat\":37.55135,\"buyerPin\":\"JD_9246d5fef2f7000\",\"orderStatusTime\":\"2023-08-16 09:23:57\",\"buyerTown\":\"3126\",\"orderAcceptTime\":\"2023-08-16 08:57:02\",\"srcOrderId\":\"2319644999000093\",\"isDeleted\":false,\"cancelOrderIsReadable\":true,\"deliveryStationNo\":\"12056692\",\"deliveryPackageWeight\":0.1,\"orderSkuType\":1,\"product\":[{\"skuJdPrice\":2150,\"promotionType\":1,\"skuIdIsv\":\"24910\",\"canteenMoney\":0,\"skuName\":\"快克 复方氨酚烷胺胶囊 16粒/盒\",\"firstCategoryName\":\"OTC药品\",\"skuStorePrice\":2150,\"skuPurchasePrice\":0,\"skuSpuId\":0,\"isGift\":false,\"adjustMode\":0,\"skuStockOwner\":0,\"specialServiceTag\":\"yiyao;\",\"artificerName\":\"98345\",\"skuId\":2029946321,\"upcCode\":\"6920550611010\",\"categoryId\":\"20001,20002,20017\",\"skuCount\":1,\"skuWeight\":0.1}],\"produceStationNoIsv\":\"70089\",\"pickMark\":1,\"venderProcessTime\":\"2023-08-16 09:23:56\",\"merchantPaymentDistanceFreightMoney\":0,\"buyerCityName\":\"烟台市\",\"orderVenderChargeMoney\":0,\"orderAgingType\":9,\"orderIsClosed\":true,\"orderJingdouMoney\":0,\"orderPreEndDeliveryTime\":\"2023-08-16 09:53:00\",\"orderAdditionFreightMoney\":0,\"orderBalanceUsed\":0,\"ts\":\"2023-08-16 09:23:57\",\"orderStockOwner\":3,\"popVenderId\":\"0\",\"deliveryManNo\":\"17763259440\",\"equipmentId\":\"RN_0ae7edf5a5af14d0\",\"orderPreDeliveryTime\":\"2023-08-16 09:53:00\",\"orderFreightMoney\":600,\"buyerIp\":-587179129,\"venderProcessRemark\":\"商家已同意订单取消申请\",\"venderProcessOperator\":\"system\",\"buyerFullName\":\"烟**\",\"deliveryBillNo\":\"2319644999000093\",\"storeLat\":37.55118581460164,\"orderPreStartDeliveryTime\":\"2023-08-16 09:13:00\",\"orderFinanceOrgCode\":706,\"buyerCountryName\":\"芝罘区\",\"adjustIsExists\":false,\"prescriptionJson\":\"\",\"prescriptionDTO\":{\"orderTimeFreightMoney\":0,\"isRigorous\":false,\"presaleTotalFrontMoney\":0,\"orderBizUuid\":\"0\"},\"buyerCountry\":\"3126\",\"orderCloseTime\":\"2023-08-16 09:23:57\",\"transmissionTime\":\"2023-08-16 08:57:07\",\"preNotifyTime\":\"2023-08-16 08:56:56\",\"orderBuyerRemark\":\"\\n缺货时电话与我沟通\",\"orderGoodsMoney\":2150,\"buyerMobile\":\"15501095071,2705\",\"deliveryStationName\":\"立健药店新桥店\",\"orderDiscountMoney\":200,\"businessTag\":\"dj_mobile_safe_order;dj_new_cashier;dj_new_promise_v3;dj_aging_immediately;dj_yy;yiyao;\",\"cancelRequestTime\":\"2023-08-16 09:08:52\",\"orderTakeSelfCode\":\"\",\"adjustId\":0,\"clientOrderPreStartDeliveryTime\":\"2023-08-16 09:13:00\",\"produceStationNo\":\"12056692\",\"orderStatus\":20020,\"orderPayType\":4,\"orderNum\":1,\"deliverInputTime\":\"2023-08-16 08:57:10\",\"artificerPortraitUrl\":\"\",\"srcInnerOrderId\":0,\"deliveryStationNoIsv\":\"70089\",\"platformPointsDeductionMoney\":0,\"orderPurchaseTime\":\"2023-08-16 08:56:56\",\"orgCode\":\"328788\",\"buyerLng\":121.35438,\"orderLadderFreightMoney\":0,\"userAdditionalTips\":0,\"storeLng\":121.35435981747435,\"updatePin\":\"system\",\"buyerProvince\":\"0\",\"buyerPinType\":0,\"deliveryType\":1,\"deliveryPackageVolume\":0.0,\"userTip\":0,\"deliveryManName\":\"姜锐\",\"orderBuyerPayableMoney\":2600,\"venderIntegralDeductMoney\":0,\"lastFourDigitsOfBuyerMobile\":\"4607\",\"orderBaseReceivableFreight\":0,\"orderReceivableFreight\":600,\"orderCancelRemark\":\"我自己想取消:临时有事无法收货\",\"payChannel\":8001,\"isGroupon\":false,\"printMark\":1,\"middleNumBindingId\":\"17b860883ff442ca8aa0eb3466ce9103\",\"businessType\":1,\"grouponId\":0,\"orderStartTime\":\"2023-08-16 08:56:38\",\"deliveryCarrierNo\":\"9966\",\"pickDeadline\":\"2023-08-16 09:13:00\"}]}");
//
//        JSONObject jsonObject1 = JSONObject.parseObject(jsonObject.getString("result"));
//        log.info("result信息={}", jsonObject1);

//        List<String> cardids=new ArrayList<>();
//        cardids.add("1");
//        cardids.add("2");
//        cardids.add("3");
//        cardids.add("x");
//
//        for (String s:cardids) {
//            if (NumberUtils.isNumber(s)){
//                System.out.println("1");
//            }
////            System.out.println("1");
//        }
//
//        List<String> cardidList=new ArrayList<>();
//        cardidList.add("1");
//        cardidList.add("2");
//        List<String> noFriendsCardids = (List<String>) (List) Arrays.asList(CollectionUtils.subtract(cardids, cardidList).toArray());
//        System.out.println(noFriendsCardids);


//        List<Integer> cardids=new ArrayList<>();
//        cardids.add(1);
//
//        Map<String,String> friendsMap=new HashMap<>();
//        friendsMap.put("1","1");
//        for (int i=0;i<cardids.size();i++){
//            if (friendsMap.containsKey(String.valueOf(cardids.get(0)))){
//                System.out.println(friendsMap.get(String.valueOf(cardids.get(0))));
//            }
//        }
//
//        Integer a=1;
//        if (a==1){
//            System.out.println("1");
//        }


//
//        String a = "i123";
//        String x = a;
//
//        String i = a.replace("i", "");
//
//        log.info(x);
//        log.info(i);


//        Date date=new Date();
//        System.out.println(date);
//        System.out.println(date.getTime());
//        JSONObject jsonObject=new JSONObject();
//        jsonObject.put("date",date);
//        System.out.println(jsonObject);

//        JSONObject jsonObject = new JSONObject();
//        jsonObject.put("x", "1.2");
//
//        String s = "1.2";
//        Double d = Double.parseDouble(s);
//
//        if (d==jsonObject.getDoubleValue("x")){
//            System.out.println("相等");
//        }

//        System.out.println(new Date().getTime());


//        String s = "v1";
//
//        System.out.println(s.substring(1));

//        double a = 1.0;
//        int b = 1;
//        if (a-b==0){
//            System.out.println("成功");
//        }

//        JSONObject jsonObject = new JSONObject();
//        jsonObject.put("name", "123");
//        Assert.isNull(jsonObject,"活动不存在");

//        Assert.isNull(jsonObject, "活动不存在");

//        JSONArray jsonArray=new JSONArray();
//        Assert.notNull(jsonArray, "活动不存在");

//        int x=1+1;
//        if(x==2){
//            System.out.println("成功");
//        }
//        Assert.isTrue(x!=2,"活动不存在");

//        JSONObject jsonObject = new JSONObject();
//        jsonObject.put("x",2);
//        int x=2;
//        if (x==jsonObject.getInteger("x")){
//            System.out.println("成功");
//        }

        //测试性能   ->  第一种方式在7秒左右，第二种方式在9秒左右
//        int x = 0;
//        long l = System.currentTimeMillis();

//        for (int i = 0; i < 10; i++) {
//            for (int j = 0; j < 1000000000; j++) {
//                if (i * j % 2 == 0) {
//                    x++;
//                }
//            }
//        }

//        for (int i = 0; i < 1000000000; i++) {
//            for (int j = 0; j < 10; j++) {
//                if (i * j % 2 == 0) {
//                    x++;
//                }
//            }
//        }
//        System.out.println(System.currentTimeMillis() - l);

//        System.out.println((int)Math.floor(new BigDecimal(2).divide(new BigDecimal(0.3),BigDecimal.ROUND_DOWN).doubleValue()));

        //获取int集合最小值
//        List<Integer> numList = new ArrayList<>();
//        numList.add(1);
//        numList.add(2);
//        numList.add(10);
//        System.out.println(Collections.min(numList));

//        int x=1;
//        Integer y=1;
//        int z=2;
//        if (z==x+y){
//            System.out.println("成功");
//        }

//        int a=1;
//        Integer b=1;
//        if (a==b){
//            System.out.println("成功1");
//        }

//        Integer a=1;
//        Integer b=1;
//        Integer c=2;
//        if (c.equals(a+b)){
//            System.out.println("成功2");
//        }

//        String jsonResult = "[{\n" +
//                "\t\"name\": \"哈哈\",\n" +
//                "\t\"number\": \"1234\",\n" +
//                "\t\"descriptionItems\": [{\n" +
//                "\t\t\"itemDetail\": \"1991111\",\n" +
//                "\t\t\"ITEMID\": \"12011204\",\n" +
//                "\t\t\"ITEMNAME\": \"卧槽\",\n" +
//                "\t\t\"PARITEMID\": \"\"\n" +
//                "\t}]\n" +
//                "}]";
//
//        //将json字符串的key值均转为小写
//        List<Map<String, Object>> projectSiteList = (List<Map<String, Object>>) JSONArray.parse(jsonResult);
//        List<Map<String, Object>> maps = lowerCaseList(projectSiteList);
//        System.out.println(JSON.toJSONString(maps));

//        log.info("登录信息={},{}",1,2);


//        try {
//           List<String> strings = new ArrayList<>();
//            System.out.println(strings.size());
//
//        }catch (Exception e){
//            e.printStackTrace();
//        }

//        try {
//            String s = null;
//            if (s.equals("")){
//                System.out.println("成功");
//            }
//
//        }catch (Exception e){
//        }
//        System.out.println(1);

//        String s = "[{\"placepointid\":\"89702\",\"goodsid\":\"242219\",\"stock\":\"4\"},{\"placepointid\":\"89702\",\"goodsid\":\"242847\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"244620\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"244995\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"245406\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"245538\",\"stock\":\"3\"},{\"placepointid\":\"89702\",\"goodsid\":\"24559\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"248279\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"248607\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"249029\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"249031\",\"stock\":\"4\"},{\"placepointid\":\"89702\",\"goodsid\":\"249287\",\"stock\":\"5\"},{\"placepointid\":\"89702\",\"goodsid\":\"24931\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"24945\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"249471\",\"stock\":\"1124\"},{\"placepointid\":\"89702\",\"goodsid\":\"249506\",\"stock\":\"3\"},{\"placepointid\":\"89702\",\"goodsid\":\"249509\",\"stock\":\"9\"},{\"placepointid\":\"89702\",\"goodsid\":\"249592\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"25069\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"251994\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"252051\",\"stock\":\"5\"},{\"placepointid\":\"89702\",\"goodsid\":\"252121\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"252395\",\"stock\":\"10\"},{\"placepointid\":\"89702\",\"goodsid\":\"252527\",\"stock\":\"6\"},{\"placepointid\":\"89702\",\"goodsid\":\"253315\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"25604\",\"stock\":\"4\"},{\"placepointid\":\"89702\",\"goodsid\":\"257212\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"257479\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"257748\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"2586\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"260232\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"26112\",\"stock\":\"4\"},{\"placepointid\":\"89702\",\"goodsid\":\"261833\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"26193\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"264741\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"26616\",\"stock\":\"8\"},{\"placepointid\":\"89702\",\"goodsid\":\"266307\",\"stock\":\"1\"},{\"placepointid\":\"89702\",\"goodsid\":\"267122\",\"stock\":\"16\"},{\"placepointid\":\"89702\",\"goodsid\":\"275100\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"27596\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"277784\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"277952\",\"stock\":\"6\"},{\"placepointid\":\"89702\",\"goodsid\":\"27805\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"278799\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"279147\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"27918\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"281305\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"28235\",\"stock\":\"6\"},{\"placepointid\":\"89702\",\"goodsid\":\"282843\",\"stock\":\"446\"},{\"placepointid\":\"89702\",\"goodsid\":\"284228\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"284234\",\"stock\":\"3\"},{\"placepointid\":\"89702\",\"goodsid\":\"284414\",\"stock\":\"3\"},{\"placepointid\":\"89702\",\"goodsid\":\"284453\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"284666\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"284968\",\"stock\":\"2\"},{\"placepointid\":\"89702\",\"goodsid\":\"284998\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"286297\",\"stock\":\"97\"},{\"placepointid\":\"89702\",\"goodsid\":\"286560\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"286652\",\"stock\":\"2\"},{\"placepointid\":\"89702\",\"goodsid\":\"286787\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"286824\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"286825\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"287765\",\"stock\":\"5\"},{\"placepointid\":\"89702\",\"goodsid\":\"287843\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"288542\",\"stock\":\"16\"},{\"placepointid\":\"89702\",\"goodsid\":\"288571\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"289054\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"289055\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"289292\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"289528\",\"stock\":\"9\"},{\"placepointid\":\"89702\",\"goodsid\":\"289798\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"289832\",\"stock\":\"5\"},{\"placepointid\":\"89702\",\"goodsid\":\"29012\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"29086\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"29091\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"291376\",\"stock\":\"9\"},{\"placepointid\":\"89702\",\"goodsid\":\"291387\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"291731\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"291754\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"29192\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"292033\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"292825\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"292892\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"293011\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"293062\",\"stock\":\"12\"},{\"placepointid\":\"89702\",\"goodsid\":\"293114\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"293160\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"293307\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"293332\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"293576\",\"stock\":\"5\"},{\"placepointid\":\"89702\",\"goodsid\":\"294684\",\"stock\":\"1\"},{\"placepointid\":\"89702\",\"goodsid\":\"297466\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"297586\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"29775\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"298345\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"29844\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"298901\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"298969\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"299000\",\"stock\":\"4\"},{\"placepointid\":\"89702\",\"goodsid\":\"299119\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"299598\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"3000\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"300081\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"300233\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"301024\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"301049\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"301419\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"301621\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"302044\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"303202\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"303207\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"303865\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"30505\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"30510\",\"stock\":\"5\"},{\"placepointid\":\"89702\",\"goodsid\":\"30536\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"30957\",\"stock\":\"8\"},{\"placepointid\":\"89702\",\"goodsid\":\"316641\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"316935\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"317216\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"317963\",\"stock\":\"1\"},{\"placepointid\":\"89702\",\"goodsid\":\"317964\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"317973\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"31857\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"319306\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"3196\",\"stock\":\"6\"},{\"placepointid\":\"89702\",\"goodsid\":\"320215\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"320703\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"320722\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"321075\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"321471\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"321705\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"322251\",\"stock\":\"47\"},{\"placepointid\":\"89702\",\"goodsid\":\"322412\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"322461\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"322560\",\"stock\":\"61\"},{\"placepointid\":\"89702\",\"goodsid\":\"322687\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"322688\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"322744\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"3234\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"3236\",\"stock\":\"5\"},{\"placepointid\":\"89702\",\"goodsid\":\"323772\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"323963\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"324131\",\"stock\":\"1\"},{\"placepointid\":\"89702\",\"goodsid\":\"325031\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"325152\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"325404\",\"stock\":\"2\"},{\"placepointid\":\"89702\",\"goodsid\":\"326388\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"326642\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"326701\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"326805\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"326953\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"327138\",\"stock\":\"35\"},{\"placepointid\":\"89702\",\"goodsid\":\"327147\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"327182\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"327394\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"327429\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"327624\",\"stock\":\"20\"},{\"placepointid\":\"89702\",\"goodsid\":\"327680\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"327683\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"327984\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"328112\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"32813\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"328328\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"328594\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"328712\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"328728\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"328762\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"328791\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"328805\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"328872\",\"stock\":\"5\"},{\"placepointid\":\"89702\",\"goodsid\":\"329075\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"329238\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"329678\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"329809\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"329974\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"329976\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"330054\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"330190\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"330447\",\"stock\":\"21\"},{\"placepointid\":\"89702\",\"goodsid\":\"330467\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"330588\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"330676\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"331558\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"331563\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"331897\",\"stock\":\"3\"},{\"placepointid\":\"89702\",\"goodsid\":\"332108\",\"stock\":\"6\"},{\"placepointid\":\"89702\",\"goodsid\":\"332118\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"332128\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"332300\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"332327\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"332370\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"332561\",\"stock\":\"9\"},{\"placepointid\":\"89702\",\"goodsid\":\"332899\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"3332\",\"stock\":\"22\"},{\"placepointid\":\"89702\",\"goodsid\":\"333204\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"333207\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"333222\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"333410\",\"stock\":\"32\"},{\"placepointid\":\"89702\",\"goodsid\":\"333473\",\"stock\":\"0\"},{\"placepointid\":\"89702\",\"goodsid\":\"333523\",\"stock\":\"0\"}]\n";
//        JSONArray jsonArray = JSONObject.parseArray(s);
//        for (int i = 0; i < jsonArray.size(); i++) {
//            JSONObject json = jsonArray.getJSONObject(i);
//            System.out.println(json);
//        }


//        List<Demo> list=new ArrayList<>();
//        Demo demo=new Demo();
//        demo.setName("1");
//        list.add(demo);
//        list.forEach(x -> {
//            System.out.println(x.getName());
//        });

//        List<Demo> list = new ArrayList<>();
//        Demo demo = new Demo();
//        demo.setName("1");
//        list.add(demo);
//        list.stream().forEach(x -> {
//            System.out.println(x.getName());
//        });
//        String s = "20240325165117";
//
//
//        String year=s.substring(0,4);
//        String month=s.substring(4,6);
//        String day=s.substring(6,8);
//        String hour=s.substring(8,10);
//        String minute=s.substring(10,12);
//        String seconds=s.substring(12,14);
//        String payTime = year+"-"+month+"-"+day+" "+hour+":"+minute+":"+seconds;
//        System.out.println(payTime);
//
//
//        String s1="{\n" +
//                "    \"insuplcAdmdvs\": \"370613\",\n" +
//                "    \"acctFlag\": \"0\",\n" +
//                "    \"payChnlInfo\": {\n" +
//                "        \"payChnlId\": \"WX\",\n" +
//                "        \"payChnlName\": \"微信\"\n" +
//                "    },\n" +
//                "    \"setl_sync_state\": \"0\",\n" +
//                "    \"begntime\": \"2024-03-25 04:50:36\",\n" +
//                "    \"setlinfo\": {\n" +
//                "        \"mdtrtCertType\": \"01\",\n" +
//                "        \"acctPay\": 4,\n" +
//                "        \"clrType\": \"11\",\n" +
//                "        \"actPayDedc\": 4,\n" +
//                "        \"fundPaySumamt\": 0,\n" +
//                "        \"setlId\": \"37000000000432160003\",\n" +
//                "        \"psnCashPay\": 0,\n" +
//                "        \"psnType\": \"1101\",\n" +
//                "        \"naty\": \"01\",\n" +
//                "        \"brdy\": \"1991-06-07\",\n" +
//                "        \"psnNo\": \"10514083010009549442\",\n" +
//                "        \"cvlservPay\": 0,\n" +
//                "        \"hifesPay\": 0,\n" +
//                "        \"hifdmPay\": 0,\n" +
//                "        \"acctMulaidPay\": 0,\n" +
//                "        \"clrWay\": \"1\",\n" +
//                "        \"certno\": \"370602199106071318\",\n" +
//                "        \"overlmtSelfpay\": 0,\n" +
//                "        \"balc\": 278.33,\n" +
//                "        \"poolPropSelfpay\": 0,\n" +
//                "        \"hifpPay\": 0,\n" +
//                "        \"psnName\": \"张畅\",\n" +
//                "        \"psnPartAmt\": 4,\n" +
//                "        \"hifmiPay\": 0,\n" +
//                "        \"preselfpayAmt\": 0,\n" +
//                "        \"psnCertType\": \"01\",\n" +
//                "        \"gend\": \"1\",\n" +
//                "        \"hospPartAmt\": 0,\n" +
//                "        \"insutype\": \"310\",\n" +
//                "        \"medType\": \"11\",\n" +
//                "        \"hifobPay\": 0,\n" +
//                "        \"mafPay\": 0,\n" +
//                "        \"inscpScpAmt\": 4,\n" +
//                "        \"medinsSetlId\": \"H37064003478202403251651165730\",\n" +
//                "        \"medfeeSumamt\": 4,\n" +
//                "        \"cvlservFlag\": \"0\",\n" +
//                "        \"fulamtOwnpayAmt\": 0,\n" +
//                "        \"othPay\": 0,\n" +
//                "        \"mdtrtId\": \"37000000000351420002\",\n" +
//                "        \"age\": 32,\n" +
//                "        \"setlTime\": \"2024-03-25 16:51:16\"\n" +
//                "    },\n" +
//                "    \"setldetail\": [\n" +
//                "\n" +
//                "    ],\n" +
//                "    \"SETLINFO\": {\n" +
//                "        \"setl_time\": \"2024-03-25 16:51:16\",\n" +
//                "        \"cvlserv_pay\": 0,\n" +
//                "        \"hifdm_pay\": 0,\n" +
//                "        \"cvlserv_flag\": \"0\",\n" +
//                "        \"med_type\": \"11\",\n" +
//                "        \"brdy\": \"1991-06-07\",\n" +
//                "        \"naty\": \"01\",\n" +
//                "        \"psn_cash_pay\": 0,\n" +
//                "        \"certno\": \"370602199106071318\",\n" +
//                "        \"hifmi_pay\": 0,\n" +
//                "        \"psn_no\": \"10514083010009549442\",\n" +
//                "        \"act_pay_dedc\": 4,\n" +
//                "        \"mdtrt_cert_type\": \"01\",\n" +
//                "        \"balc\": 278.33,\n" +
//                "        \"medins_setl_id\": \"H37064003478202403251651165730\",\n" +
//                "        \"psn_cert_type\": \"01\",\n" +
//                "        \"acct_mulaid_pay\": 0,\n" +
//                "        \"clr_way\": \"1\",\n" +
//                "        \"hifob_pay\": 0,\n" +
//                "        \"oth_pay\": 0,\n" +
//                "        \"medfee_sumamt\": 4,\n" +
//                "        \"hifes_pay\": 0,\n" +
//                "        \"gend\": \"1\",\n" +
//                "        \"mdtrt_id\": \"37000000000351420002\",\n" +
//                "        \"acct_pay\": 4,\n" +
//                "        \"fund_pay_sumamt\": 0,\n" +
//                "        \"fulamt_ownpay_amt\": 0,\n" +
//                "        \"hosp_part_amt\": 0,\n" +
//                "        \"setl_id\": \"37000000000432160003\",\n" +
//                "        \"inscp_scp_amt\": 4,\n" +
//                "        \"insutype\": \"310\",\n" +
//                "        \"maf_pay\": 0,\n" +
//                "        \"psn_name\": \"张畅\",\n" +
//                "        \"psn_part_amt\": 4,\n" +
//                "        \"pool_prop_selfpay\": 0,\n" +
//                "        \"psn_type\": \"1101\",\n" +
//                "        \"hifp_pay\": 0,\n" +
//                "        \"overlmt_selfpay\": 0,\n" +
//                "        \"preselfpay_amt\": 0,\n" +
//                "        \"age\": 32,\n" +
//                "        \"clr_type\": \"11\"\n" +
//                "    }\n" +
//                "}";
//
//        System.out.println(JSON.toJSONString(s1));


//        String s = "123455";
//        System.out.println(s.replace("55", "123"));


        // 输出格式化后的日期
//        System.out.println("当天的日期为：" + new SimpleDateFormat("yyyyMMdd").format(new Date()));


//        String s = "{\n" +
//                "\"errortext\": \"SUCCESS:{请求成功}\",\n" +
//                "\"errorcode\": \"0\",\n" +
//                "\"content\": \"交易时间,公众账号 ID,商户号,子商户号,设备号,微信订单号,商户订" +
//                "单号,用户标识,交易类型,交易状态,付款银行,货币种类,总金额,代金券或立减优惠金额,微" +
//                "信退款单号,商户退款单号,退款金额,代金券或立减优惠退款金额,退款类型,退款状态,商品" +
//                "名称,商户数据包,手续费,费率,医保支付流水,医院订单号,医保业务流水号,医保业务单据" +
//                "号,医疗机构退款流水号,医保撤销流水号,医保撤销单据号,医疗机构编码,医保外部交易支付" +
//                "结算成功时间,医保支付资金,医保自费资金,医保总交易金额,撤销金额,医保外部撤销成功时" +
//                "间,医院名称,订单支付类型,是否允许预结算费用发生变化,订单支付方式,订单号,退款订单" +
//                "号,订单下单时间,订单状态,订单自费金额,订单医保金额,订单总金额,微信医保支付总单号, 微信医保支付退款总单号,是否已进行医保对账,医保个账金额,医保统筹金额,医保其他金额, 系统参考号,医保个账金额退款金额,医保统筹退款金额\\r\\n2022-09-29 13:17:55,wxab\n" +
//                "a53cfb609e0e2e,1609560662,,,,,oIdXs5RunDt5tICrYnMEUCSPLX4\n" +
//                "0,,,,,,,,,,,,,DW 支付测试,,,,I22092935212125598,DWTEST1664428541000pay,\n" +
//                "DWTEST1664428541000pay,,,,,H37010200138,2022-09-29 13:17:54,1.00,0.0\n" +
//                "0,1.00,,,山东省千佛山医院,DiagPay,1,2,DWTEST1664428541000pay,,2022-09-2\n" +
//                "9 13:17:44,SUCCESS,0.00,1.00,1.00,M22092935212125598,,,1.00,0.00,0.0\n" +
//                "0,,,\\r\\n2022-09-29 13:38:41,wxaba53cfb609e0e2e,1609560662,,,,,oIdXs5R\n" +
//                "unDt5tICrYnMEUCSPLX40,,,,,,,,,,,,,DW 支付测试,,,,I22092935212127486,DWT\n" +
//                "EST1664429877000pay,DWTEST1664429877000pay,,,,,H37010200138,2022-09-2\n" +
//                "9 13:38:40,1.00,0.00,1.00,,,山东省千佛山医院,DiagPay,1,2,DWTEST16644298\n" +
//                "77000pay,,2022-09-29 13:38:33,SUCCESS,0.00,1.00,1.00,M220929352121274\n" +
//                "86,,,1.00,0.00,0.00,,,\\r\\n2022-09-29 13:49:00,wxaba53cfb609e0e2e,1609\n" +
//                "560662,,,,,oIdXs5RunDt5tICrYnMEUCSPLX40,,,,,,,,,,,,,DW 支付测试,,,,I220\n" +
//                "92935212128516,DWTEST1664430490000pay,DWTEST1664430490000pay,,,,,H370\n" +
//                "10200138,2022-09-29 13:49:00,1.00,0.00,1.00,,,山东省千佛山医院,DiagPay,\n" +
//                "1,2,DWTEST1664430490000pay,,2022-09-29 13:48:52,SUCCESS,0.00,1.00,1.0\n" +
//                "0,M22092935212128516,,,1.00,0.00,0.00,,,\\r\\n2022-09-29 14:17:47,wxaba\n" +
//                "53cfb609e0e2e,1609560662,,,,,oIdXs5RunDt5tICrYnMEUCSPLX4\n" +
//                "0,,,,,,,,,,,,,DW 支付测试,,,,I22092935212132257,DWTEST1664432206000pay,\n" +
//                "DWTEST1664432206000pay,,,,,H37010200138,2022-09-29 14:17:47,1.00,0.0\n" +
//                "0,1.00,,,山东省千佛山医院,DiagPay,1,2,DWTEST1664432206000pay,,2022-09-2\n" +
//                "9 14:17:40,SUCCESS,0.00,1.00,1.00,M22092935212132257,,,1.00,0.00,0.0\n" +
//                "0,,,\\r\\n2022-09-29 15:15:27,wxaba53cfb609e0e2e,1609560662,,,,,oIdXs5R\n" +
//                "unDt5tICrYnMEUCSPLX40,,,,,,,,,,,,,DW 支付测试,,,,I22092935212144355,DWT\n" +
//                "EST1664435605000pay,DWTEST1664435605000pay,,,,,H37010200138,2022-09-2\n" +
//                "9 15:15:27,10.00,0.00,10.00,,,山东省千佛山医院,DiagPay,1,2,DWTEST166443\n" +
//                "5605000pay,,2022-09-29 15:15:19,SUCCESS,0.00,10.00,10.00,M22092935212\n" +
//                "144355,,,3.60,6.40,0.00,,,\\r\\n2022-09-29 15:24:11,wxaba53cfb609e0e2e,\n" +
//                "1609560662,,,,,oIdXs5RunDt5tICrYnMEUCSPLX40,,,,,,,,,,,,,DW 支付测试,,,,\n" +
//                "I22092935212146268,DWTEST1664436203000pay,DWTEST1664436203000pay,,,,,\n" +
//                "H37010200138,2022-09-29 15:24:11,10.00,0.00,10.00,,,山东省千佛山医院,Di\n" +
//                "agPay,1,2,DWTEST1664436203000pay,,2022-09-29 15:24:03,SUCCESS,0.00,1\n" +
//                "0.00,10.00,M22092935212146268,,,3.60,6.40,0.00,,,\\r\\n\"\n" +
//                "}";
//
//        JSONObject jsonObject = JSONObject.parseObject(s);
//
//        List<String> result = Arrays.asList(jsonObject.getString("content").split("\\r\\n"));
//        List<String> paramsList = Arrays.asList(result.get(0).replace(" ", "").split(","));
//        System.out.println("参数集合" + paramsList);
//        System.out.println("分割后集合长度"+result.size());
//        List<WxBill> wxBillList = new ArrayList<>();
//        for (int i = 1; i < result.size(); i++) {
//            List<String> dataList = new ArrayList<>(Arrays.asList(result.get(i).split(",")));
//            if (dataList.size() < paramsList.size()) {
//                int differenceSize = paramsList.size() - dataList.size();
//                for (int j = 0; j < differenceSize; j++) {
//                    dataList.add("");
//                }
//            }
//            wxBillList.add(getWxBill(paramsList, dataList));
//        }
//
//        System.out.println(JSON.parseArray(JSON.toJSONString(wxBillList)));


//        String s="{\n" +
//                "\"errortext\": \"success\",\n" +
//                "\"content\": \"setl_time,med_type,user_name,id_no,insuplc_admdvs,med\n" +
//                "fee_sumamt,hosp_part_amt,hosp_part_amt,psn_part_amt,acct_pay,psn_cash\n" +
//                "_pay,acct_mulaid_pay,fund_pay_sumamt,hifp_pay,cvlserv_pay,hifes_pay,h\n" +
//                "ifmi_pay,hifob_pay,maf_pay,oth_pay,inscp_scp_amt,fulamt_ownpay_amt,ov\n" +
//                "erlmt_selfpay,preselfpay_amt,act_pay_dedc,pool_prop_selfpay,setl_id,p\n" +
//                "ay_ord_id,med_org_ord,org_no,org_area,scene,operator_no,operator_nam\n" +
//                "e,medins_setl_id\\r\\n2022-09-29 15:24:43,11,辛根,371428199812023018,37\n" +
//                "0199,-10,0,0,-3.6,-3.6,0,0,-6.4,0,0,0,0,0,0,0,-8,0,0,-2,-8,0,37010000\n" +
//                "000024890603,ORD378900202209291524000000169,DWTEST1664436203000pay,37\n" +
//                "0100011041,null,0,null,null,H37010200138202209291524431324\\r\\n2022-09\n" +
//                "-29 15:24:10,11,辛根,371428199812023018,370199,10,0,0,3.6,3.6,0,0,6.\n" +
//                "4,0,0,0,0,0,0,6.4,8,0,0,2,8.8,0,37010000000024890602,ORD3789002022092\n" +
//                "91524000000169,DWTEST1664436203000pay,370100011041,null,0,null,null,H\n" +
//                "37010200138202209291524101323\\r\\n2022-09-29 15:17:47,11,辛根,37142819\n" +
//                "9812023018,370199,-10,0,0,-3.6,-3.6,0,0,-6.4,0,0,0,0,0,0,0,-8,0,0,-2,\n" +
//                "-8,0,37010000000024890600,ORD378900202209291515050000166,DWTEST166443\n" +
//                "5605000pay,370100011041,null,0,null,null,H370102001382022092915174713\n" +
//                "13\\r\\n2022-09-29 15:15:26,11,辛根,371428199812023018,370199,10,0,0,3.\n" +
//                "6,3.6,0,0,6.4,0,0,0,0,0,0,6.4,8,0,0,2,8.8,0,37010000000024890599,ORD3\n" +
//                "78900202209291515050000166,DWTEST1664435605000pay,370100011041,null,\n" +
//                "0,null,null,H37010200138202209291515261312\\r\\n2022-09-29 14:19:05,11, 辛根,371428199812023018,370199,-1,0,0,-1,-1,0,0,0,0,0,0,0,0,0,0,-0.8,\n" +
//                "0,0,-0.2,-0.8,0,37010000000024890593,ORD378900202209291417340000163,D\n" +
//                "WTEST1664432206000pay,370100011041,null,0,null,null,H3701020013820220\n" +
//                "9291419051301\\r\\n2022-09-29 14:17:46,11,辛根,371428199812023018,37019\n" +
//                "9,1,0,0,1,1,0,0,0,0,0,0,0,0,0,0,0.8,0,0,0.2,1.6,0,3701000000002489059\n" +
//                "1,ORD378900202209291417340000163,DWTEST1664432206000pay,370100011041,\n" +
//                "null,0,null,null,H37010200138202209291417461300\\r\\n2022-09-29 13:49:2\n" +
//                "0,11,辛根,371428199812023018,370199,-1,0,0,-1,-1,0,0,0,0,0,0,0,0,0,0,\n" +
//                "-0.8,0,0,-0.2,-0.8,0,37010000000024890587,ORD378900202209291348480000\n" +
//                "161,DWTEST1664430490000pay,370100011041,null,0,null,null,H37010200138\n" +
//                "202209291349201293\\r\\n2022-09-29 13:48:59,11,辛根,371428199812023018,\n" +
//                "370199,1,0,0,1,1,0,0,0,0,0,0,0,0,0,0,0.8,0,0,0.2,1.6,0,37010000000024\n" +
//                "890586,ORD378900202209291348480000161,DWTEST1664430490000pay,37010001\n" +
//                "1041,null,0,null,null,H37010200138202209291348591289\\r\\n2022-09-29 1\n" +
//                "3:41:40,11,辛根,371428199812023018,370199,-1,0,0,-1,-1,0,0,0,0,0,0,0,\n" +
//                "0,0,0,-0.8,0,0,-0.2,-0.8,0,37010000000024890582,ORD378900202209291338\n" +
//                "290000160,DWTEST1664429877000pay,370100011041,null,0,null,null,H37010\n" +
//                "200138202209291341401285\\r\\n2022-09-29 13:38:39,11,辛根,3714281998120\n" +
//                "23018,370199,1,0,0,1,1,0,0,0,0,0,0,0,0,0,0,0.8,0,0,0.2,1.6,0,37010000\n" +
//                "000024890580,ORD378900202209291338290000160,DWTEST1664429877000pay,37\n" +
//                "0100011041,null,0,null,null,H37010200138202209291338391284\\r\\n2022-09\n" +
//                "-29 13:22:54,11,辛根,371428199812023018,370199,-1,0,0,-1,-1,0,0,0,0,\n" +
//                "0,0,0,0,0,0,-0.8,0,0,-0.2,-0.8,0,37010000000024890577,ORD378900202209\n" +
//                "291316220000158,DWTEST1664428541000pay,370100011041,null,0,xingenhi,x\n" +
//                "ingenhi,H37010200138202209291322541276\\r\\n2022-09-29 13:17:54,11,辛\n" +
//                "根,371428199812023018,370199,1,0,0,1,1,0,0,0,0,0,0,0,0,0,0,0.8,0,0,0.\n" +
//                "2,1.6,0,37010000000024890576,ORD378900202209291316220000158,DWTEST166\n" +
//                "4428541000pay,370100011041,null,0,null,null,H370102001382022092913175\n" +
//                "31275\\r\\n\",\n" +
//                "\"errorcode\": \"0\"\n" +
//                "}";
//        JSONObject jsonObject = JSONObject.parseObject(s);
//        List<String> result = Arrays.asList(jsonObject.getString("content").split("\\r\\n"));
//        System.out.println("集合长度"+result.size());
//        for (int i=0;i<result.size();i++){
//            List<String> dataList = new ArrayList<>(Arrays.asList(result.get(i).split(",")));
//
//            System.out.println("第"+i+"数据"+result.get(i));
//            System.out.println("数据详情"+dataList);
//            System.out.println("数据详情长度"+dataList.size());
//
//        }

//        new BigDecimal("");
//
//        String s = null;
//
//        if (s==null){
//
//        }

//        System.out.println(new Date());

//        Map<String,Object>map = new HashMap<String, Object>();
//        map.put("abc",null);
//        Object xxx= map.get("abc");
//        System.out.println(xxx);
//
//        System.out.println("参数"+String.valueOf(xxx));
//        System.out.println(StringUtils.isNotBlank(String.valueOf(xxx)));

//        System.out.println(String.valueOf(null));


//        DateTimeFormatter df = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
        //2.要转换的对象
        // LocalDateTime time = LocalDateTime.now();

        //3.发动功能
        //        String localTime = df.format(time);
        //        System.out.println("LocalDateTime转成String类型的时间："+localTime);

        //3.LocalDate发动，将字符串转换成  df格式的LocalDateTime对象，的功能
//        LocalDateTime LocalTime = LocalDateTime.parse("",df);
//        Calendar c = Calendar.getInstance();
//        c.setTime(new Date());
//        c.add(Calendar.DATE, -1);
//        System.out.println(c.getTime());

//        boolean b;
//        try {
//            boolean rxDetlQuery = true;
//            if (rxDetlQuery) {
//                b = true;
//            } else {
//                return;
//            }
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }
//        if (b) {
//           log.info("成功");
//        }


//        String[] myArray = { "Apple", "Banana", "Orange" };
//        List<String> myList = Arrays.asList(myArray);
////上面两个语句等价于下面一条语句
//        List<String> myList1 = Arrays.asList("Apple","Banana", "Orange");
//
//        System.out.println(myList);
//        System.out.println(myList1);
//
//
//
//        Integer[] myArray1 = { 1, 2, 3 };
//        List myList2 = Arrays.asList(myArray1);
//        System.out.println(myList2.size());//1
//        System.out.println(myList2.get(0));//数组地址值
//        System.out.println(myList2.get(1));//报错：ArrayIndexOutOfBoundsException
//        int [] array=(int[]) myList2.get(0);
//        System.out.println(array[0]);//1


//        String s = "{\"platform_shop_id\":2232746155,\"event_id\":\"2406046123576308823\",\"cur_reverse_event\":{\"refund_status\":10,\"refund_reason_desc\":\"\\u4e70\\u591a\\/\\u4e70\\u9519\\/\\u4e70\\u5c11\",\"return_goods_status\":0,\"operator_role\":10,\"last_return_goods_status\":0,\"reason_code\":7006,\"event_id\":\"2406046123576308823\",\"last_refund_status\":0,\"refund_order_id\":\"2406049462173778823\",\"occur_time\":1717470601954,\"reason_content\":\"\",\"order_id\":\"4088230150776303199\",\"image_list\":[]},\"refund_order_id\":\"2406049462173778823\",\"order_id\":\"4088230150776303199\"}";
//        System.out.println(JSONObject.parseObject(s));


//        List<WxBill> list=new ArrayList<>();
//
//        WxBill wxBill=new WxBill();
//        wxBill.setOrderTime("2022-04-05 00:00:00");
//
//        list.add(wxBill);
//
//        WxBill wxBill1=new WxBill();
//        wxBill1.setOrderTime("2022-04-03 00:00:00");
//        list.add(wxBill1);
//
//
//        WxBill wxBill2=new WxBill();
//        wxBill2.setOrderTime("2022-04-08 00:00:00");
//        list.add(wxBill2);
//
//
//        WxBill wxBill3=new WxBill();
//        wxBill3.setOrderTime("2022-04-01 00:00:00");
//        list.add(wxBill3);
//
//        //根据券结束日期升序排序
//        Collections.sort(list, new Comparator<WxBill>() {
//            public int compare(WxBill c1, WxBill c2) {
//                //大于返回1；小于返回-1；等于返回0
//                return c1.getOrderTime().compareTo(c2.getOrderTime());
//            }
//        });
//
//        for (int i=0;i<list.size();i++){
//            System.out.println(list.get(i).getOrderTime());
//        }


//        SimpleDateFormat ft = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//        System.out.println(ft.format(new Date()));

//        String posturl = "https://kjlm-1316800649.cos.ap-nanjing.myqcloud.com/images/4971710524659#4971710364439-0/1/0.png";
//        checkPicUrl(posturl);


//        cn.hutool.json.JSONObject jsonObject=new cn.hutool.json.JSONObject();
//        jsonObject.accumulate("msgtype","text");
//
//        cn.hutool.json.JSONObject jsonObject1=new cn.hutool.json.JSONObject();
//        jsonObject1.accumulate("content","测试");
//        List<String> list=new ArrayList<>();
//        list.add("13356914971");
//        jsonObject1.accumulate("mentioned_mobile_list",list);
//        jsonObject.accumulate("text",jsonObject1);
//
//        HttpUtils.sendPost("https://qyapi.weixin.qq.com/cgi-bin/webhook/send?key=f109df03-e873-4048-a7ff-b17ed919701e",jsonObject.toString());

//        DateFormat yyyyMMddHHmmss = new SimpleDateFormat("yyyyMMddhhmmss");
//        String notify="20240705170852";
//        try {
//            Date parse = yyyyMMddHHmmss.parse(notify);
//            System.out.println(parse);
//
//            DateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
//            System.out.println(dateFormat.format(parse));
//        } catch (Exception e) {
//            throw new RuntimeException(e);
//        }

//        String s = "{\"msg\":\"操作成功\",\"code\":1000,\"data\":{\"transaction_id\":\"4200002360202407113701318554\",\"mch_customs_no_0\":\"3706960CA0\",\"deposit_transaction_id_0\":\"\",\"sign\":\"8EB87DFFA79D9763ED36EB5100B4D497\",\"count\":1,\"err_code\":\"0\",\"state_0\":\"SUCCESS\",\"return_msg\":\"成功\",\"err_code_des\":\"ok\",\"mch_id\":\"1629137474\",\"verify_department_trade_id_0\":\"0711522344228016\",\"explanation_0\":\"0|ok\",\"verify_department_0\":\"UNIONPAY\",\"cert_check_result_0\":\"SAME\",\"appid\":\"wxf3968739ce806e7d\",\"modify_time_0\":\"20240711111415\",\"result_code\":\"SUCCESS\",\"return_code\":\"SUCCESS\",\"customs_0\":\"NINGBO\"}}";
//        System.out.println(JSONObject.parseObject(s));


//        Demo demo = null;
//
//        Demo finalActivity = demo;
//
//        if (finalActivity==null){
//            System.out.println("1111");
//        }

//        String s = "xxxxxxxxxxxxxxxxxxxxxxx";
//        System.out.println(truncateString(s,0));


//        String s = "{\n" +
//                "    \"errcode\": 0,\n" +
//                "    \"errmsg\": \"ok\",\n" +
//                "    \"external_contact\": {\n" +
//                "        \"external_userid\": \"wm09BfCgAASq1WjxU5ZxAbukcAJLCrlw\",\n" +
//                "        \"name\": \"郝涛\",\n" +
//                "        \"type\": 1,\n" +
//                "        \"avatar\": \"http://wx.qlogo.cn/mmhead/XzhF92tBceyF7YOiayrMn4pDoicGmZFNVfY1Tp4ricicUKicLR2wtXjCEw42Uh9XKqg1gAltSpOdQicDo/0\",\n" +
//                "        \"gender\": 1,\n" +
//                "        \"unionid\": \"omYf4vyprauz00l92RkQLgW-T3dg\"\n" +
//                "    },\n" +
//                "    \"follow_user\": [\n" +
//                "        {\n" +
//                "            \"userid\": \"584\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1613894363,\n" +
//                "            \"tags\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "                \"15106381423\"\n" +
//                "            ],\n" +
//                "            \"add_way\": 2,\n" +
//                "            \"oper_userid\": \"wm09BfCgAASq1WjxU5ZxAbukcAJLCrlw\"\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"userid\": \"11085\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1617007397,\n" +
//                "            \"tags\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"add_way\": 1,\n" +
//                "            \"oper_userid\": \"wm09BfCgAASq1WjxU5ZxAbukcAJLCrlw\"\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"userid\": \"28386\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1645088972,\n" +
//                "            \"tags\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"add_way\": 202,\n" +
//                "            \"oper_userid\": \"27869\"\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"userid\": \"20324\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1713858883,\n" +
//                "            \"tags\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"add_way\": 202,\n" +
//                "            \"oper_userid\": \"35505\"\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"userid\": \"29842\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1613804410,\n" +
//                "            \"tags\": [\n" +
//                "                {\n" +
//                "                    \"group_name\": \"商品喜好分类\",\n" +
//                "                    \"tag_name\": \"钙片\",\n" +
//                "                    \"type\": 1,\n" +
//                "                    \"tag_id\": \"et09BfCgAAlHKQR2qd50WVFIGcyTwwBg\"\n" +
//                "                },\n" +
//                "                {\n" +
//                "                    \"group_name\": \"会员分类\",\n" +
//                "                    \"tag_name\": \"一般\",\n" +
//                "                    \"type\": 1,\n" +
//                "                    \"tag_id\": \"et09BfCgAAe2wCVCyZdy1aDdXxMk2m9w\"\n" +
//                "                },\n" +
//                "                {\n" +
//                "                    \"group_name\": \"疾病分类\",\n" +
//                "                    \"tag_name\": \"美容减肥\",\n" +
//                "                    \"type\": 1,\n" +
//                "                    \"tag_id\": \"et09BfCgAA_2E0TXFNLbg4VCuedQdfQg\"\n" +
//                "                },\n" +
//                "                {\n" +
//                "                    \"group_name\": \"疾病分类\",\n" +
//                "                    \"tag_name\": \"气血不足\",\n" +
//                "                    \"type\": 1,\n" +
//                "                    \"tag_id\": \"et09BfCgAAiusbbeW4oD5KhnmvDK-XvQ\"\n" +
//                "                },\n" +
//                "                {\n" +
//                "                    \"group_name\": \"商品喜好分类\",\n" +
//                "                    \"tag_name\": \"儿童产品\",\n" +
//                "                    \"type\": 1,\n" +
//                "                    \"tag_id\": \"et09BfCgAAWlnPNhSSdJ1BRs9ZP82EAQ\"\n" +
//                "                },\n" +
//                "                {\n" +
//                "                    \"group_name\": \"活动优惠\",\n" +
//                "                    \"tag_name\": \"喜欢，要通知\",\n" +
//                "                    \"type\": 1,\n" +
//                "                    \"tag_id\": \"et09BfCgAAglpbtkYaRGg3DbqjHj2tsw\"\n" +
//                "                }\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"add_way\": 1,\n" +
//                "            \"oper_userid\": \"wm09BfCgAASq1WjxU5ZxAbukcAJLCrlw\"\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"userid\": \"9386\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1701157098,\n" +
//                "            \"tags\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"add_way\": 1,\n" +
//                "            \"oper_userid\": \"wm09BfCgAASq1WjxU5ZxAbukcAJLCrlw\"\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"userid\": \"3137\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1616899782,\n" +
//                "            \"tags\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"add_way\": 1,\n" +
//                "            \"oper_userid\": \"wm09BfCgAASq1WjxU5ZxAbukcAJLCrlw\"\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"userid\": \"7797\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1617332467,\n" +
//                "            \"tags\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"add_way\": 0\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"userid\": \"29181\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1657936784,\n" +
//                "            \"tags\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"add_way\": 202\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"userid\": \"35053\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1720516385,\n" +
//                "            \"tags\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "                \"15106381423\"\n" +
//                "            ],\n" +
//                "            \"add_way\": 2,\n" +
//                "            \"oper_userid\": \"35053\"\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"userid\": \"5625\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1678413365,\n" +
//                "            \"tags\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"add_way\": 202,\n" +
//                "            \"oper_userid\": \"35505\"\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"userid\": \"36606\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1684547667,\n" +
//                "            \"tags\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"add_way\": 1,\n" +
//                "            \"oper_userid\": \"wm09BfCgAASq1WjxU5ZxAbukcAJLCrlw\"\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"userid\": \"27623\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1711764408,\n" +
//                "            \"tags\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"add_way\": 0\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"userid\": \"35505\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1722317955,\n" +
//                "            \"tags\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"add_way\": 1,\n" +
//                "            \"oper_userid\": \"wm09BfCgAASq1WjxU5ZxAbukcAJLCrlw\"\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"userid\": \"8527\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1610523218,\n" +
//                "            \"tags\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"add_way\": 1,\n" +
//                "            \"oper_userid\": \"wm09BfCgAASq1WjxU5ZxAbukcAJLCrlw\"\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"userid\": \"17716\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1615970695,\n" +
//                "            \"tags\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"add_way\": 1,\n" +
//                "            \"oper_userid\": \"wm09BfCgAASq1WjxU5ZxAbukcAJLCrlw\"\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"userid\": \"1870\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1718778376,\n" +
//                "            \"tags\": [\n" +
//                "                {\n" +
//                "                    \"group_name\": \"个人标签\",\n" +
//                "                    \"tag_name\": \"估计很健康\",\n" +
//                "                    \"type\": 2\n" +
//                "                },\n" +
//                "                {\n" +
//                "                    \"group_name\": \"会员分类\",\n" +
//                "                    \"tag_name\": \"母婴\",\n" +
//                "                    \"type\": 1,\n" +
//                "                    \"tag_id\": \"et09BfCgAAAB8L3RwGickDfXMuPn7JLQ\"\n" +
//                "                },\n" +
//                "                {\n" +
//                "                    \"group_name\": \"疾病分类\",\n" +
//                "                    \"tag_name\": \"痛风\",\n" +
//                "                    \"type\": 1,\n" +
//                "                    \"tag_id\": \"et09BfCgAAdQ2_y8YiwZ2IDUuYbbgfvw\"\n" +
//                "                },\n" +
//                "                {\n" +
//                "                    \"group_name\": \"母婴\",\n" +
//                "                    \"tag_name\": \"奶粉\",\n" +
//                "                    \"type\": 1,\n" +
//                "                    \"tag_id\": \"et09BfCgAARvvhzf9uYMWo2h0qzp9QsA\"\n" +
//                "                },\n" +
//                "                {\n" +
//                "                    \"group_name\": \"商品喜好分类\",\n" +
//                "                    \"tag_name\": \"保健品\",\n" +
//                "                    \"type\": 1,\n" +
//                "                    \"tag_id\": \"et09BfCgAAGBenPjm0Yz-BDC6zW1IvGg\"\n" +
//                "                },\n" +
//                "                {\n" +
//                "                    \"group_name\": \"商品喜好分类\",\n" +
//                "                    \"tag_name\": \"阿胶补血类\",\n" +
//                "                    \"type\": 1,\n" +
//                "                    \"tag_id\": \"et09BfCgAAV71V9gtL2O5x8IqEKu8RfQ\"\n" +
//                "                },\n" +
//                "                {\n" +
//                "                    \"group_name\": \"个人标签\",\n" +
//                "                    \"tag_name\": \"回房间放假\",\n" +
//                "                    \"type\": 2\n" +
//                "                },\n" +
//                "                {\n" +
//                "                    \"group_name\": \"疾病分类\",\n" +
//                "                    \"tag_name\": \"脱发\",\n" +
//                "                    \"type\": 1,\n" +
//                "                    \"tag_id\": \"et09BfCgAA7lMvpBRemph0bNBcuhc13A\"\n" +
//                "                }\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"add_way\": 1,\n" +
//                "            \"oper_userid\": \"wm09BfCgAASq1WjxU5ZxAbukcAJLCrlw\"\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"userid\": \"19962\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1652065216,\n" +
//                "            \"tags\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"add_way\": 1,\n" +
//                "            \"oper_userid\": \"wm09BfCgAASq1WjxU5ZxAbukcAJLCrlw\"\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"userid\": \"37801\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1703569256,\n" +
//                "            \"tags\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"add_way\": 0\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"userid\": \"25074\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1716365546,\n" +
//                "            \"tags\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"add_way\": 1,\n" +
//                "            \"oper_userid\": \"wm09BfCgAASq1WjxU5ZxAbukcAJLCrlw\"\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"userid\": \"37012\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1720836193,\n" +
//                "            \"tags\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"add_way\": 1,\n" +
//                "            \"oper_userid\": \"wm09BfCgAASq1WjxU5ZxAbukcAJLCrlw\"\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"userid\": \"33935\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1721640822,\n" +
//                "            \"tags\": [\n" +
//                "                {\n" +
//                "                    \"group_name\": \"商品喜好分类\",\n" +
//                "                    \"tag_name\": \"蛋白粉\",\n" +
//                "                    \"type\": 1,\n" +
//                "                    \"tag_id\": \"et09BfCgAALW37reFPzhqcXBGFhE4MIw\"\n" +
//                "                },\n" +
//                "                {\n" +
//                "                    \"group_name\": \"疾病分类\",\n" +
//                "                    \"tag_name\": \"胃病\",\n" +
//                "                    \"type\": 1,\n" +
//                "                    \"tag_id\": \"et09BfCgAAvO4jRoNjCqZSnc8fExRRkA\"\n" +
//                "                },\n" +
//                "                {\n" +
//                "                    \"group_name\": \"会员分类\",\n" +
//                "                    \"tag_name\": \"VIP付费会员\",\n" +
//                "                    \"type\": 1,\n" +
//                "                    \"tag_id\": \"et09BfCgAAO-QrMxFmQrqpObVB0ZvZlA\"\n" +
//                "                }\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"add_way\": 1,\n" +
//                "            \"oper_userid\": \"wm09BfCgAASq1WjxU5ZxAbukcAJLCrlw\"\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"userid\": \"1422\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1647509762,\n" +
//                "            \"tags\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"add_way\": 1,\n" +
//                "            \"oper_userid\": \"wm09BfCgAASq1WjxU5ZxAbukcAJLCrlw\"\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"userid\": \"18406\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1720575966,\n" +
//                "            \"tags\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"add_way\": 202,\n" +
//                "            \"oper_userid\": \"35505\"\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"userid\": \"9864\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1649206218,\n" +
//                "            \"tags\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"add_way\": 1,\n" +
//                "            \"oper_userid\": \"wm09BfCgAASq1WjxU5ZxAbukcAJLCrlw\"\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"userid\": \"29788\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1685524363,\n" +
//                "            \"tags\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"add_way\": 1,\n" +
//                "            \"oper_userid\": \"wm09BfCgAASq1WjxU5ZxAbukcAJLCrlw\"\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"userid\": \"25221\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1705912757,\n" +
//                "            \"tags\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"add_way\": 1,\n" +
//                "            \"oper_userid\": \"wm09BfCgAASq1WjxU5ZxAbukcAJLCrlw\"\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"userid\": \"18596120007\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1711436706,\n" +
//                "            \"tags\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"add_way\": 1,\n" +
//                "            \"oper_userid\": \"wm09BfCgAASq1WjxU5ZxAbukcAJLCrlw\"\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"userid\": \"38698\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1718869278,\n" +
//                "            \"tags\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"add_way\": 202,\n" +
//                "            \"oper_userid\": \"1870\"\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"userid\": \"832\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1721351030,\n" +
//                "            \"tags\": [\n" +
//                "                {\n" +
//                "                    \"group_name\": \"个人标签\",\n" +
//                "                    \"tag_name\": \"养生\",\n" +
//                "                    \"type\": 2\n" +
//                "                },\n" +
//                "                {\n" +
//                "                    \"group_name\": \"商品喜好分类\",\n" +
//                "                    \"tag_name\": \"中药养生\",\n" +
//                "                    \"type\": 1,\n" +
//                "                    \"tag_id\": \"et09BfCgAA7z0yCh-TQ0csOX9TDHlXZg\"\n" +
//                "                },\n" +
//                "                {\n" +
//                "                    \"group_name\": \"会员分类\",\n" +
//                "                    \"tag_name\": \"重要\",\n" +
//                "                    \"type\": 1,\n" +
//                "                    \"tag_id\": \"et09BfCgAA2dinL5I8iNCAIpEbMl7RuQ\"\n" +
//                "                },\n" +
//                "                {\n" +
//                "                    \"group_name\": \"疾病分类\",\n" +
//                "                    \"tag_name\": \"气血不足\",\n" +
//                "                    \"type\": 1,\n" +
//                "                    \"tag_id\": \"et09BfCgAAiusbbeW4oD5KhnmvDK-XvQ\"\n" +
//                "                },\n" +
//                "                {\n" +
//                "                    \"group_name\": \"活动优惠\",\n" +
//                "                    \"tag_name\": \"喜欢，要通知\",\n" +
//                "                    \"type\": 1,\n" +
//                "                    \"tag_id\": \"et09BfCgAAglpbtkYaRGg3DbqjHj2tsw\"\n" +
//                "                }\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"add_way\": 1,\n" +
//                "            \"oper_userid\": \"wm09BfCgAASq1WjxU5ZxAbukcAJLCrlw\"\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"userid\": \"1094\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1611275175,\n" +
//                "            \"tags\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"add_way\": 1,\n" +
//                "            \"oper_userid\": \"wm09BfCgAASq1WjxU5ZxAbukcAJLCrlw\"\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"userid\": \"19267\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1625810101,\n" +
//                "            \"tags\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"add_way\": 1,\n" +
//                "            \"oper_userid\": \"wm09BfCgAASq1WjxU5ZxAbukcAJLCrlw\"\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"userid\": \"27472\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1645087806,\n" +
//                "            \"tags\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"add_way\": 202,\n" +
//                "            \"oper_userid\": \"27869\"\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"userid\": \"17880\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1678412455,\n" +
//                "            \"tags\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"add_way\": 202,\n" +
//                "            \"oper_userid\": \"35505\"\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"userid\": \"32794\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1718760023,\n" +
//                "            \"tags\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"add_way\": 1,\n" +
//                "            \"oper_userid\": \"wm09BfCgAASq1WjxU5ZxAbukcAJLCrlw\"\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"userid\": \"27622\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1611301126,\n" +
//                "            \"tags\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"add_way\": 0\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"userid\": \"14819\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1648197178,\n" +
//                "            \"tags\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"add_way\": 1,\n" +
//                "            \"oper_userid\": \"wm09BfCgAASq1WjxU5ZxAbukcAJLCrlw\"\n" +
//                "        },\n" +
//                "        {\n" +
//                "            \"userid\": \"34013\",\n" +
//                "            \"remark\": \"郝涛\",\n" +
//                "            \"description\": \"\",\n" +
//                "            \"createtime\": 1669280532,\n" +
//                "            \"tags\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"remark_mobiles\": [\n" +
//                "\n" +
//                "            ],\n" +
//                "            \"add_way\": 1,\n" +
//                "            \"oper_userid\": \"wm09BfCgAASq1WjxU5ZxAbukcAJLCrlw\"\n" +
//                "        }\n" +
//                "    ]\n" +
//                "}";
//
//        JSONObject resJson = JSONObject.parseObject(s);
//        if (resJson.getInteger("errcode") == 0 && resJson.containsKey("follow_user")) {
//            List tagArrName = new ArrayList();
//            JSONArray jsonArray = JSONObject.parseArray(resJson.getString("follow_user"));
//            for (int i = 0; i < jsonArray.size(); i++) {
//                JSONObject dtlJson = JSONObject.parseObject(jsonArray.get(i).toString());
//                if ("".equals(dtlJson.getString("userid"))) {
//                    String tagArr = dtlJson.getString("tags");
//                    JSONArray tagArrArray = JSONArray.parseArray(tagArr);
//                    tagArrArray.stream().forEach(item -> {
//                        JSONObject tagArrDtl = JSONObject.parseObject(item.toString());
//                        tagArrName.add(tagArrDtl.getString("tag_name"));
//                    });
//                    break;
//                }
//            }
//            if (tagArrName.size() > 0) {
//                log.info(tagArrName.toString());
//            }
//        }


//        String s = "123";
//        if (s.contains("1")) {
//            System.out.println("1");
//        }

//        String s = "{\"msg\":\"{\\\"code\\\":200,\\\"success\\\":true,\\\"message\\\":\\\"成功\\\",\\\"time\\\":1747278006,\\\"data\\\":\\\"eb26731a-7fe2-4d0c-a154-b47e1ea56643\\\"}\",\"code\":200}";
//
//        JSONObject jsonObject = JSONObject.parseObject(s);
//
//        JSONObject json = JSONObject.parseObject(jsonObject.getString("msg"));
//        System.out.println(json);


//        Date d1 = new Date();// 获取当前时间
//        Date d2 = DateUtils.addDays(d1, -25);
//        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
//        System.out.println(sdf.format(d2));
//        System.out.println(sdf.format(d1));

        System.out.println(new Date().getTime());
    }

    public static String truncateString(String str, int length) {
        if (str.length() <= length) {
            return str;
        } else {
            return str.substring(0, length);
        }
    }


    private static void checkPicUrl(String posturl) throws IOException {
        URL url = new URL(posturl);
        HttpURLConnection urlcon = (HttpURLConnection) url.openConnection();
        urlcon.setRequestMethod("GET");
        urlcon.setRequestProperty("Content-type", "application/x-www-form-urlencoded");
        if (urlcon.getResponseCode() == HttpURLConnection.HTTP_OK) {
            System.out.println(HttpURLConnection.HTTP_OK + posturl + ":posted ok!");
            System.out.println("正常");
        } else {
            System.out.println(urlcon.getResponseCode() + posturl + ":Bad post...");
            System.out.println("找不到");
        }
    }

    private WxBill getWxBill(List<String> paramsList, List<String> dataList) {
        return WxBill.builder()
                .tradingHour(getParam(paramsList, dataList, "交易时间"))
                .officialAccountId(getParam(paramsList, dataList, "公众账号ID"))
                .mchid(getParam(paramsList, dataList, "商户号"))
                .subMchid(getParam(paramsList, dataList, "子商户号"))
                .deviceNumber(getParam(paramsList, dataList, "设备号"))
                .wxOrderNo(getParam(paramsList, dataList, "微信订单号"))
                .merchantOrderNo(getParam(paramsList, dataList, "商户订单号"))
                .userId(getParam(paramsList, dataList, "用户标识"))
                .tradeType(getParam(paramsList, dataList, "交易类型"))
                .tradeStatus(getParam(paramsList, dataList, "交易状态"))
                .payBank(getParam(paramsList, dataList, "付款银行"))
                .currencyType(getParam(paramsList, dataList, "货币种类"))
                .totalFee(getParam(paramsList, dataList, "总金额"))
                .couponFee(getParam(paramsList, dataList, "代金券或立减优惠金额"))
                .wxRefundNo(getParam(paramsList, dataList, "微信退款单号"))
                .merchantRefundNo(getParam(paramsList, dataList, "商户退款单号"))
                .refundFee(getParam(paramsList, dataList, "退款金额"))
                .couponRefundFee(getParam(paramsList, dataList, "代金券或立减优惠退款金额"))
                .refundType(getParam(paramsList, dataList, "退款类型"))
                .refundStatus(getParam(paramsList, dataList, "退款状态"))
                .goodsName(getParam(paramsList, dataList, "商品名称"))
                .attach(getParam(paramsList, dataList, "商户数据包"))
                .serviceCharge(getParam(paramsList, dataList, "手续费"))
                .rate(getParam(paramsList, dataList, "费率"))
                .ybPayForRollver(getParam(paramsList, dataList, "医保支付流水"))
                .hospitalOrderNo(getParam(paramsList, dataList, "医院订单号"))
                .ybBusinessForRollver(getParam(paramsList, dataList, "医保业务流水号"))
                .ybBusinessDocumentNumber(getParam(paramsList, dataList, "医保业务单据号"))
                .medicalRefundForRollver(getParam(paramsList, dataList, "医疗机构退款流水号"))
                .ybCancelForRollver(getParam(paramsList, dataList, "医保撤销流水号"))
                .ybCancelDocumentNumber(getParam(paramsList, dataList, "医保撤销单据号"))
                .ybOrganizationCode(getParam(paramsList, dataList, "医疗机构编码"))
                .ybExternalPaySettleTime(getParam(paramsList, dataList, "医保外部交易支付结算成功时间"))
                .ybPayForAmount(getParam(paramsList, dataList, "医保支付资金"))
                .ybSelfPayForAmount(getParam(paramsList, dataList, "医保自费资金"))
                .ybTotalPayForAmount(getParam(paramsList, dataList, "医保总交易金额"))
                .cancelForAmount(getParam(paramsList, dataList, "撤销金额"))
                .ybExternalCancelSettleTime(getParam(paramsList, dataList, "医保外部撤销成功时间"))
                .hospitalName(getParam(paramsList, dataList, "医院名称"))
                .orderPayType(getParam(paramsList, dataList, "订单支付类型"))
                .allowPreSettleFeeChange(getParam(paramsList, dataList, "是否允许预结算费用发生变化"))
                .orderPayWay(getParam(paramsList, dataList, "订单支付方式"))
                .orderNo(getParam(paramsList, dataList, "订单号"))
                .refundOrderNo(getParam(paramsList, dataList, "退款订单号"))
                .orderTime(getParam(paramsList, dataList, "订单下单时间"))
                .orderStatus(getParam(paramsList, dataList, "订单状态"))
                .orderSelfPayForAmount(getParam(paramsList, dataList, "订单自费金额"))
                .orderYbAmount(getParam(paramsList, dataList, "订单医保金额"))
                .orderTotalAmount(getParam(paramsList, dataList, "订单总金额"))
                .wxybPayOrderNo(getParam(paramsList, dataList, "微信医保支付总单号"))
                .wxybPayRefundOrderNo(getParam(paramsList, dataList, "微信医保支付退款总单号"))
                .isYbReconciliation(getParam(paramsList, dataList, "是否已进行医保对账"))
                .ybPersonalAmount(getParam(paramsList, dataList, "医保个账金额"))
                .ybtcAmount(getParam(paramsList, dataList, "医保统筹金额"))
                .ybOtherAmount(getParam(paramsList, dataList, "医保其他金额"))
                .systemReferenceNumber(getParam(paramsList, dataList, "系统参考号"))
                .ybPersonalRefundAmount(getParam(paramsList, dataList, "医保个账金额退款金额"))
                .ybtcRefundAmount(getParam(paramsList, dataList, "医保统筹退款金额"))
                .build();
    }

    private String getParam(List<String> paramsList, List<String> dataList, String paramName) {
        int index = findIndex(paramsList, paramName);
        if (index != -1) {
            return dataList.get(index);
        }
        return null;
    }

    public static int findIndex(List<String> list, String target) {
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).equals(target)) {
                return i;
            }
        }
        return -1;
    }


    public static String getSubStringAfterFirstNewLine(String str) {
        // 使用正则表达式查找第一个换行符
        Pattern pattern = Pattern.compile("\n");
        Matcher matcher = pattern.matcher(str);

        // 如果找到了第一个换行符
        if (matcher.find()) {
            // 获取第一个换行符后面的字符串
            String subString = str.substring(matcher.start() + 1);
            return subString;
        } else {
            // 如果没有找到换行符，则返回空字符串
            return "";
        }
    }

    public List<Map<String, Object>> lowerCaseList(List<Map<String, Object>> beforMapList) {
        List<Map<String, Object>> resultList = new ArrayList<Map<String, Object>>();
        if (!CollectionUtils.isEmpty(beforMapList)) {
            Map<String, Object> resultMap = null;
            for (Map<String, Object> beforMap : beforMapList) {
                resultMap = new HashMap<String, Object>();
                for (String key : beforMap.keySet()) {
                    if (beforMap.get(key) instanceof JSONArray) {
                        JSONArray jsonArray = JSONObject.parseArray(beforMap.get(key).toString());
                        List<Map<String, Object>> maps = lowerCaseList((List<Map<String, Object>>) JSONArray.parse(jsonArray.toJSONString()));
                        resultMap.put(key.toLowerCase(), maps);
                    } else {
                        resultMap.put(key.toLowerCase(), beforMap.get(key));
                    }
                }
                resultList.add(resultMap);
            }
        }
        return resultList;
    }


    /**
     * BeanMerge，对象属性合并(比beanCopy好用)
     *
     * @Author zhengkai.blog.csdn.net
     */
    public static <M> void merge(M target, M destination) throws Exception {
        //获取目标bean
        BeanInfo beanInfo = Introspector.getBeanInfo(target.getClass());
        // 遍历所有属性
        for (PropertyDescriptor descriptor : beanInfo.getPropertyDescriptors()) {
            // 如果是可写属性
            if (descriptor.getWriteMethod() != null) {
                Object defaultValue = descriptor.getReadMethod().invoke(destination);
                //可以使用StringUtil.isNotEmpty(defaultValue)来判断
                if (defaultValue != null && !"".equals(defaultValue)) {
                    //用非空的defaultValue值覆盖到target去
                    descriptor.getWriteMethod().invoke(target, defaultValue);
                }
            }
        }
    }

    /**
     * 扣子试用
     */
    @Test
    void coze() {
//        String url = "https://www.coze.cn/store/agent/7480101772376457243?bot_id=true";
//
//        String token = "pat_MXZZG8jmMbdSB8O6DGTN6KfLaRPKRjZziqoRLuojooK1AudKceV34Utzo4PUrnag";
//        TokenAuth authCli = new TokenAuth(token);
//
//        CozeAPI coze =
//                new CozeAPI.Builder()
//                        .baseURL(Consts.COZE_CN_BASE_URL)
//                        .auth(authCli)
//                        .client(new OkHttpClient.Builder().build())
//                        .build();
//
//        Map<String, Object> data = new HashMap<>();
//        data.put("input", "生成一个小孩玩玩具的视频");
//        data.put("model","cogvideox-flash");
//
//        // 构建运行工作流的请求
//        RunWorkflowReq request = RunWorkflowReq.builder()
//                .workflowID("7480101772376457243")
//                .parameters(data)
//                .build();
//        // 调用工作流
//        RunWorkflowResp response = coze.workflows().runs().create(request);
//        // 处理响应
//        System.out.println("工作流运行结果: " + response);


        // 1. 获取认证信息
//        String token = "pat_MXZZG8jmMbdSB8O6DGTN6KfLaRPKRjZziqoRLuojooK1AudKceV34Utzo4PUrnag"; // 替换为你的个人访问令牌
//        String botID = "7481178605540638720"; // 替换为你的智能体 ID
//        String userID = "syn"; // 用户 ID，可以是任意字符串
//
//        // 2. 初始化认证客户端
//        TokenAuth authCli = new TokenAuth(token);
//
//        // 3. 初始化 CozeAPI 客户端
//        CozeAPI coze = new CozeAPI.Builder()
//                .baseURL(Consts.COZE_CN_BASE_URL)
//                .auth(authCli)
//                .readTimeout(100000)
//                .build();
//        coze.
//
//        // 4. 构建请求
//        CreateChatReq request = CreateChatReq.builder()
//                .botID(botID)
//                .userID(userID)
//                .messages(Collections.singletonList(Message.buildUserQuestionText("你好，我想做个小孩玩玩具的视频")))
//                .build();
//
//        // 5. 发送请求并处理响应
//        coze.chat().stream(request).blockingForEach(event -> {
//            if (ChatEventType.CONVERSATION_MESSAGE_DELTA.equals(event.getEvent())) {
//                System.out.print(event.getMessage().getContent());
//            }
//            if (ChatEventType.CONVERSATION_CHAT_COMPLETED.equals(event.getEvent())) {
//                System.out.println("Token usage:" + event.getChat().getUsage().getTokenCount());
//            }
//        });
//
//        // 6. 关闭客户端
//        coze.shutdownExecutor();
    }


}
