class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {

        if (!wordList.contains(endWord)) return 0;

        if (beginWord.equals(endWord)) return 1;

        Map<String, List<String>> similar = new HashMap<>();

        for (String word : wordList){

            addWildcards(word, similar);

        }

        addWildcards(beginWord, similar);

        Deque<String> queue = new ArrayDeque<>();

        queue.offer(beginWord);

        Set<String> visitedWords = new HashSet<>();
        Set<String> visitedWildcards = new HashSet<>();

        visitedWords.add(beginWord);

        int level = 1;

        while (!queue.isEmpty()){

            int levelSize = queue.size();

            for (int i = 0; i < levelSize; i++){

                String curr = queue.poll();

                for (int j = 0; j < curr.length(); j++){

                    String pattern = createPattern(curr, j);

                    if (!visitedWildcards.add(pattern)){
                        continue;
                    }

                    List<String> words = similar.get(pattern);

                    for (String currSim : words){

                        if(visitedWords.contains(currSim)){
                            continue;
                        }

                        if (currSim.equals(endWord)){
                            return level + 1;
                        }

                        visitedWords.add(currSim);
                        queue.add(currSim);
                        

                    }

                }

            }

            level++;

        }

        return 0;

    }

    private void addWildcards(String word, Map<String, List<String>> similar){

        for (int i = 0; i < word.length(); i++){

            String wildCard = createPattern(word, i);

            similar.computeIfAbsent(wildCard, k -> new ArrayList<>()).add(word);
        
        }

    }

    private String createPattern(String word, int index){

        StringBuilder wildCard = new StringBuilder(word);
        wildCard.setCharAt(index, '*');
        return wildCard.toString();

    }

}
