class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {

        Map<String, List<String>> adj = new HashMap<>();
        int wordSize = beginWord.length();

        for (String word : wordList){

            createAndStoreAllWildcards(word, adj);

        }

        createAndStoreAllWildcards(beginWord, adj);

        Set<String> seen = new HashSet<>();

        Deque<String> toProcess = new ArrayDeque<>();

        toProcess.offer(beginWord);

        int currLevel = 0;
        int levelSize = 0;

        while (!toProcess.isEmpty()){

            currLevel++;
            levelSize = toProcess.size();

            for (int level = 0; level < levelSize; level++){

                String currWord = toProcess.poll();

                for (int i = 0; i < wordSize; i++){

                    List<String> currList = adj.get(createWildcard(currWord, i));

                    if (currList == null) continue;

                    for (String adjWord : currList){

                        if (!seen.add(adjWord)) continue;

                        if(adjWord.equals(endWord)){
                            return currLevel + 1;
                        }

                        toProcess.offer(adjWord);

                    }

                }
            }

        }

        return 0;
        
    }

    private void createAndStoreAllWildcards(String word, Map<String, List<String>> adj){

        for (int i = 0; i < word.length(); i++){

            String wildcard = createWildcard(word, i);
            adj.computeIfAbsent(wildcard, k -> new ArrayList<>());
            adj.get(wildcard).add(word);

        }

    }

    private String createWildcard(String word, int index){

        StringBuilder wildcard = new StringBuilder(word);
        wildcard.setCharAt(index, '*');
        return wildcard.toString();

    }
}
