public static class Dominoes
{
    public static bool CanChain(IEnumerable<(int, int)> dominoes)
    {
        var degrees = new Dictionary<int, int>();
        var neighbors = new Dictionary<int, HashSet<int>>();

        foreach (var (left, right) in dominoes)
        {
            if (!degrees.ContainsKey(left))
            {
                degrees[left] = 0;
                neighbors[left] = [];
            }

            if (!degrees.ContainsKey(right))
            {
                degrees[right] = 0;
                neighbors[right] = [];
            }

            degrees[left]++;
            degrees[right]++;
            neighbors[left].Add(right);
            neighbors[right].Add(left);
        }

        if (degrees.Values.Any(degree => degree % 2 != 0))
        {
            return false;
        }

        if (degrees.Count == 0)
        {
            return true;
        }

        var visited = new HashSet<int>();
        var pending = new Queue<int>();
        var start = degrees.Keys.First();
        pending.Enqueue(start);
        visited.Add(start);

        while (pending.TryDequeue(out var current))
        {
            foreach (var neighbor in neighbors[current])
            {
                if (visited.Add(neighbor))
                {
                    pending.Enqueue(neighbor);
                }
            }
        }

        return visited.Count == degrees.Count;
    }
}