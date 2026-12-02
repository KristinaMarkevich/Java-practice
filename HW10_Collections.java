/        🟢 Задание 1. Список имён

//        Создайте List<String> и добавьте 4 имени. Затем:
//        выведите размер списка;
//        замените второе имя на другое;
//        удалите первое имя;
//        выведите каждое оставшееся имя через for-each в формате Привет, <имя>.

        List<String> names = new ArrayList<>();
        names.add("Kris");
        names.add("Nikita");
        names.add("Weronika");
        names.add("Marie");

//        System.out.println(names.size());
//        names.set(1, "Ilya");
//        System.out.println(names.get(1));
//        names.remove(0);
//        System.out.println(names.get(0));
//
//        for(String name : names){
//            System.out.println("Hello, " + name);
//        }


//🟢 Задание 2. Сумма и максимум
//        Создайте List<Integer> из пяти чисел на ваш выбор.
//                С помощью одного цикла for-each найдите и выведите сумму и наибольшее число.
//

        List<Integer> ages = new ArrayList<>();
        ages.add(7);
        ages.add(3);
        ages.add(12);
        ages.add(5);
        ages.add(9);

        int sum = 0;
        int max = ages.get(0);
        for(int number : ages){
            sum += number;
            if(max < number){
                max = number;
            }
        }
//        System.out.println("Sum: " + sum + ", Max age: " + max);

//🟡 Задание 3. Уникальные слова
//
//        Создайте List<String> из 6 слов, где некоторые повторяются. Затем:
//        создайте Set<String> и добавьте в него все слова из списка через for-each;
//        выведите, сколько слов в списке и сколько уникальных слов;
//        проверьте через contains, есть ли в множестве какое-то конкретное слово.

        List<String> words = new ArrayList<>();
        words.add("Hello");
        words.add("Aloha");
        words.add("Hello");
        words.add("Guten tag");
        words.add("Ola");
        words.add("Ola");

        Set<String> uniqueWords = new HashSet<>();
        for(String value : words){
            uniqueWords.add(value);
        }
        System.out.println("Words size: " + words.size() + ", Unique words size: " + uniqueWords.size());
        System.out.println(uniqueWords.contains("HOla"));


//🟡 Задание 4. Возраст по имени
//
//        Создайте Map<String, Integer> и добавьте возраст у трёх людей. Проверьте два имени: одно существующее, второе нет.
//            Для каждого выведите возраст либо сообщение, что имени нет. Обязательно используйте containsKey и переменную name, а не повторяющуюся строку.

        Map<String, Integer> employees = new HashMap<>();
        employees.put("Kris", 29);
        employees.put("Nikita", 2);
        employees.put("Nika", 31);

       String name = "Kris";
       if(employees.containsKey(name)){
           System.out.println(name + ": " + employees.get(name));
       } else {
           System.out.println("Name not found");
       }



//           🔴 Задание 5. Список учеников
//
//        Используйте свой класс Student. Создайте List<Student> и добавьте трёх учеников.
//                С помощью for-each выведите данные каждого ученика и посчитайте сумму их возрастов (или оценок, смотря какие поля у вашего класса).

        List<Student> classA = new ArrayList<>();
        classA.add(new Student("Kris", 29));
        Student olya = new Student("Olya", 22);
        Student ira = new Student("Ira", 24);
        classA.add(olya);
        classA.add(ira);

        int sumAge = 0;
       for(Student person : classA){
           System.out.println("Name: " + person.getName());
           sumAge += person.getAge();
       }
       System.out.println(sumAge);

//🔴 Задание 6. Самый старший ученик
//
//        Используйте свой класс Student. Создайте List<Student> из пяти учеников с разными возрастами.
//                С помощью for-each найдите и выведите:
//        имя самого старшего ученика;
//        количество учеников старше 20 лет;
//        средний возраст.

        List<Student> classB = new ArrayList<>();
        classB.add(new Student("Nick",28));
        classB.add(new Student("Lucy",18));
        classB.add(new Student("Katniss",21));
        classB.add(new Student("Batman",32));
        classB.add(new Student("Luke",17));

        int count = 0;
        double sumAge = 0;
        Student oldest = classB.get(0);

        for(Student person : classB){
            if(oldest.getAge() < person.getAge() ){
                oldest = person;
            }
            if(person.getAge() > 20){
                count++;
            }
            sumAge += person.getAge();
        }
        System.out.println("Oldest student: " + oldest.getName());
        System.out.println("Students over 20 years: " + count);
        System.out.println("Average age: " + sumAge / classB.size());

