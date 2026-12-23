class Permutations {
    int[] numbers;
    Set<Integer> permutations;
    List<List<Integer>> result;

    List<List<Integer>> permute(int[] numbers) {
        this.numbers = numbers;
        permutations = new LinkedHashSet<>();
        result = new ArrayList<>();

        helper();
        return result;
    }

    void helper() {
        if (permutations.size() == numbers.length) {
            result.add(new ArrayList<>(permutations));
            return;
        }

        for (int number : numbers) {
            if (permutations.add(number)) {
                helper();
                permutations.remove(number);
            }
        }
    }
}