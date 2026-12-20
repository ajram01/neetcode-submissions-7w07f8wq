class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {

        if (wordList == null || !wordList.contains(endWord)){
            return 0;
        }

        Map<String, List<String>> similar = new HashMap<>();
        Deque<String> words = new ArrayDeque<>();
        Set<String> seen = new HashSet<>();

        for (String word : wordList){

            for (int i = 0; i < word.length(); i++){

                similar.computeIfAbsent(createWildcard(word, i), k -> new ArrayList<>()).add(word);

            }

        }

        for (int j = 0; j < beginWord.length(); j++){

            similar.computeIfAbsent(createWildcard(beginWord, j), k -> new ArrayList<>()).add(beginWord);

        }
        words.offer(beginWord);

        int level = 1;
        
        while (!words.isEmpty()){

            int levelSize = words.size();

            for (int i = 0; i < levelSize; i++){

                String currWord = words.poll();

                for (int j = 0; j < currWord.length(); j++){

                    String wildcard = createWildcard(currWord, j);
                    List<String> neighbors = similar.remove(wildcard);

                    if (neighbors == null) continue;

                    for (String curr : neighbors){

                        if (curr.equals(endWord)){
                            return level + 1;
                        }

                        if (seen.add(curr)){
                            words.offer(curr);
                        }

                    }

                }

            }

            level++;

        }

        return 0;
        
    }

    private String createWildcard(String word, int index){

        StringBuilder wildcard = new StringBuilder(word);
        wildcard.setCharAt(index, '*');
        return wildcard.toString();


    }


}
