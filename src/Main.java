import com.sun.source.tree.BreakTree;
import org.w3c.dom.ls.LSOutput;

import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {


        int arr[] = {5, 4, 8, 6, 9, 3, 2};

      for(int i =0;i<arr.length;i++) {
          int min = i;
          for(int j=i+1;j<arr.length;j++){
              if(arr[j]<arr[min]){
                  min =j;
              }
          }
          int temp = arr[min];
          arr[min]=arr[i];
          arr[i]=temp;
      }
        System.out.println();

    }
}


        //Selection sort


//
//
//        for(int i=0;i<arr.length-1;i++){
//            int min = i;
//            for(int j=i+1;j<arr.length;j++){
//                if(arr[j]<arr[min]){
//                   min=j;
//                }
//
//
//            }
//            int imp = arr[i];
//            arr[i]=arr[min];
//            arr[min]=imp;
//
//        }
//        System.out.println(Arrays.toString(arr));
//
//    }




//        Bubble sort
//
//        for(int i=arr.length-1;i>0;i--){
//            for(int j=0;j<i;j++){
//                if(arr[j]>arr[j+1]){
//                    int temp=arr[j];
//                    arr[j]=arr[j+1];
//                    arr[j+1]=temp;
//                }
//            }
//        }
//        System.out.println(Arrays.toString(arr));
//
//
//    }

        //selection sort

//        int arr[] = {55,85,96,3,5,8,7,99};
//
//        for(int i=0;i<arr.length-1;i++){
//            int min =i;
//            for(int j=i+1;j<arr.length-1;j++){
//                if(arr[min]>arr[j]){
//                    min=j;
//                }
//            }
//            int temp = arr[i];
//            arr[i]=arr[min];
//            arr[min]=temp;
//
//        }
//
//        System.out.println(Arrays.toString(arr));
//
//
//
//    }
//}





//        public static int largestElemet(int arr[],int k){
//
//        int temp =0;
//        for(int i =0;i<arr.length;i++){
//            for(int j =0 ;j<arr.length;j++){
//                if(arr[i]>arr[j]){
//                    temp = arr[i];
//                    arr[i]=arr[j];
//                    arr[j]=temp;
//                }
//            }
//        }
//        System.out.println(Arrays.toString(arr));
//
//        int start = 0;
//        int end = arr.length-1;
//        while(start<end){
//            int
//        }
//
//        int value = arr[k-1];
//        return value;
//
//
//    }
//
//    public static void main(String[] args) {
//
//
//        int arr[] = {3,2,1,5,6,4};
//
//
//       int value = largestElemet(arr,2);
//        System.out.println(value);
//
//
//
//
//    }







//        int arr[] = {1,2,5,4,8,6,8,9};
//
//        int target =  6;
//
//
//        System.out.println(Arrays.toString(arr));
//
//        int start = 0;
//        int end = arr.length-1;
//
//
//        while(start<=end){
//
//            int mid = (start +end)/2;
//
//            if(arr[mid]==target){
//                System.out.println(mid);
//                break;
//            } else if (target>arr[mid]) {
//                start =mid+1;
//
//            }else{
//                end = mid-1;
//            }
//
//        }

































////        int arr[] = { 1, 2, 3, 4, 5, 6, 7 };
////        int range =0;
////        int k = 3;
////        int start =0;
////        int end1 =0;
////
////       while(arr[end1]>k){
////           start = end1;
////           end1 = end1*2;
////
////       }
////
////
////
////
////        int end = arr.length;
////
////
////
////        while(start<=end){
////            int mid = start+(end-start)/2;
////
////            if(k==arr[mid]){
////                System.out.println(mid);
////                break;
////            }
////            if(k>arr[mid]){
////                start = mid+1;
////            }else if(k<arr[mid]){
////                end = mid-1;
////
////            }
////            }
//
//
//        List<String> strings = Arrays.asList("java scala ruby java react spring java");
//
//        Map<String,Long> count = strings.stream().flatMap(s->Arrays.stream(s.split(" "))).collect(Collectors.groupingBy(n->n, Collectors.counting()));
//        System.out.println(count);
//
//        Map<String,Long> count1 = strings.stream().collect(Collectors.groupingBy(n->n,Collectors.counting()));
//
//
//        List<Employee> employees = Arrays.asList(
//                new Employee("Ishwar", "Kamthe", 55000, 101, "IT"),
//                new Employee("Rahul", "Sharma", 62000, 102, "HR"),
//                new Employee("Sneha", "Patil", 48000, 101, "IT"),
//                new Employee("Amit", "Deshmukh", 75000, 103, "Finance"),
//                new Employee("Priya", "Kulkarni", 53000, 104, "Marketing")
//        );
//
//        Map<String,List<Employee>> freqmap = employees.stream().collect(Collectors.groupingBy(Employee::getDepartmentName));
//
//        System.out.println(freqmap);
//
//        Set<String> set = employees.stream().map(n->n.getDepartmentName()).collect(Collectors.toSet());
//        System.out.println(set);
//
//
//    }
//
//
//
//    int[] a = new int[] { 4, 2, 7, 1 };
//    int[] b = new int[] { 8, 3, 9, 5 };
//
//    int arr[] = IntStream.concat(IntStream.of(a),IntStream.of(b)).sorted().toArray();
//
//
//
//
//
//
//













































// //. Java 8 program to perform cube on list elements and filter numbers greater than 50.
//
////        List<Integer> list = Arrays.asList(10,15,8,49,25,98,32);
////
////        List<Integer>
////valuegreaterthan50 = list.stream().map(n->n*3).filter(n->n>50).toList();
////        System.out.println(valuegreaterthan50);
//
//
//        String sample = "abcdefghiiijjjkk";
//
//       String arr[] = sample.split("");
//        System.out.println(Arrays.toString(arr));
//
//
//        Map<String,Long> freqmap = Arrays.stream(arr).collect(Collectors.groupingBy(n->n,Collectors.counting()));
//        System.out.println(freqmap);
//
//

//
//
//        //first highest salary
//
//
//        Employee highestSalary = employees.stream().sorted(Comparator.comparing(Employee::getSalary).reversed()).skip(1).findFirst().get();
//
//        System.out.println(highestSalary);
//
//        // 1.Find the names of all EmployeeDtos in the CS department, sorted by age in descending order.
//
//            List<Employee> s = employees.stream().filter(n->n.getDepartmentName().equals("IT")).sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).toList();
//
//        // 2. Group Employees by department and count how many Employees are in each department.
//
//        Map<String,Long> freqmap1 = employees.stream().collect(Collectors.groupingBy(Employee::getDepartmentName,Collectors.counting()));
//        System.out.println(freqmap1);
//
//        // 3.Find the youngest female Employee.
//
//        String name = employees.stream().filter(n->n.getDepartmentName().equals("IT")).min(Comparator.comparingDouble(Employee::getSalary)).get().getName();
//        System.out.println(name);
//
//
//        // 4. Create a map of department -> list of Employee names.
//
//        Map<String,List<String>> map = employees.stream().collect(Collectors.groupingBy(Employee::getDepartmentName,Collectors.mapping(Employee::getName,Collectors.toList())));
//        System.out.println(map);
//
//        //Find average age of people from each department
//
//        Map<String,Double> map1 = employees.stream().collect(Collectors.groupingBy(Employee::getDepartmentName,Collectors.averagingDouble(Employee::getSalary)));
//
//        //6. Get a list of unique departments Employees belong to.
//
//        List<String> uniqDept = employees.stream().map(n->n.getDepartmentName()).distinct().collect(Collectors.toList());
//        System.out.println(uniqDept);
//
//        //  //8. Group employees by department, then within each department find the maximum salary employee
//
//
//        Map<String,Optional<Employee>> fdg =employees.stream().collect(Collectors.groupingBy(Employee::getDepartmentName,Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))));
//
//
//
//        String sample1 = "hi i am ishwar arjun kamthe i am strong";
//        String arr3[] = sample1.split(" ");
//
//        Map<String,Long> freq = Arrays.stream(arr3).filter(n->!n.equals(" ")).collect(Collectors.groupingBy(n->n,Collectors.counting()));
//        System.out.println(freq);
//
//
//        String sample4 = "hi i am ishwar arjun kamthe i am strong";
//
//        String arr4 [] = sample4.split("");
//
//        Map<String,Long> freqMap = Arrays.stream(arr4).filter(n->"aeiou".contains(n)).collect(Collectors.groupingBy(n->n,Collectors.counting()));
//        System.out.println(freqMap);



//
//        // Find Maximum sub array whose length is K
//
//        int arr [] = {2,1,5,1,3,2};
//
//        int k =3;
//        int sum =0;
//        int maxSum =0;
//
//        for(int i=0; i <k;i++){
//        sum +=arr[i];
//        }
//        maxSum=sum;
//
//        for(int i=k ;i<arr.length;i++){
//        sum += arr[i];
//        sum -= arr[i-k];
//        maxSum = Math.max(sum,maxSum);
//        }
//
//                System.out.println(maxSum);



//        int arr[] = {1,2,2,3,1};
//
//       int  target = 5;
//
////        Given an array of integers and a target sum:  int
////        We can see two sub arrays [1,2,2], [2,3]. So the output should be 2.
//
//        int end =0;
//        int start =0;
//        int sum =0;
//        int count =0;
//
//        while(end<arr.length){
//            sum += arr[end];
//
//            while(sum>target && start <end){
//                sum-=arr[start];
//                start++;
//            }
//
//            if(sum==target){
//                String startstring = String.valueOf(start);
//                String endstring = String.valueOf(end);
//
//                count++;
//            }
//            end++;
//
//        }
//
//        System.out.println(count);






////        A majority element in an array is an element that appears more than n/2 times, where n is the size of
////        the array.
//        int[] nums = { 2, 2, 1, 1, 1, 2, 2 };
//
//        int majorityCount = nums.length/2;
//
//
//        HashMap<Integer,Integer> freqElement = new HashMap<>();
//
//        for(Integer i : nums){
//            freqElement.put(i,freqElement.getOrDefault(i,0)+1);
//        }
//
//        for(Map.Entry<Integer,Integer> entry:freqElement.entrySet()){
//            if(entry.getValue()>majorityCount){
//                System.out.println(entry.getKey());
//            }
//
//        }



//        private static boolean checkSubsetOrNot(int arr1[],int arr2[]){
//
//        Set<Integer> duplicateSet = new HashSet<>();
//        for(Integer i :arr1){
//            duplicateSet.add(i);
//
//        }
//
//        for(Integer i: arr2){
//            if(!duplicateSet.contains(i)){
//                return false;
//
//            }
//        }
//        return  true;
//
//    }









//        String str = "{abc}a{}ab{aba}";
//
//        int openBracket = 0;
//        int closeBracket = 0;
//
//
//        for(int i=0;i<str.length();i++){
//            if(str.charAt(i)=='{'){
//                openBracket++;
//            }else if(str.charAt(i)=='}'){
//                closeBracket++;
//            }
//        }
//
//        if(openBracket==closeBracket){
//            System.out.println("equals");
//        }else{
//            System.out.println("unequal");
//        }

//
//        int[] arr = {2, 5, 6, 4, 1, 3, 10, 8, 7};
//
//
//        List<Transaction> transactions = Arrays.asList(new Transaction("2022-01-01",100),
//                new Transaction("2022-01-01",200),
//        new Transaction("2022-01-02",300),
//        new Transaction("2022-01-02",400),
//        new Transaction("2022-01-03",500));
//
//
//        //sum of transaction amout for each day
//
//        Map<String,Integer> freq = transactions.stream().collect(Collectors.groupingBy(n->n.getDate(),Collectors.summingInt(n->n.getTransaction())));
//        System.out.println(freq);


    // Reverse the array

//
//        int[] arr = {2,5,6,4,1,3};
//        int size = arr.length-1;
//        int temp = 0;
//
//        for(int i=0;i<(arr.length)/2;i++){
//
//            temp =arr[i];
//            arr[i]= arr[size];
//            arr[size]=temp;
//            size--;
//        }
//
//
//        for (int num : arr) {
//            System.out.print(num + " ");
//        }
//
//        System.out.println(Arrays.toString(arr));

























