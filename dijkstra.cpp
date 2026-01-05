#include <iostream>
#include <vector>
#include <climits>
#include <queue>
#include <unordered_map>
#include <string>
#include <algorithm>

using namespace std;

class Edge
{
public:
    int v;
    int wt;

    Edge(int v, int wt)
    {
        this->v = v;
        this->wt = wt;
    }
};

class Dijkstra
{
public:
    vector<vector<Edge>> graph;
    unordered_map<string, int> nodeNo;
    vector<string> cities;
    vector<int> parent;

    Dijkstra(int n)
    {
        graph.resize(n);
        parent.resize(n, -1);
    }

    int getCityIndex(string city)
    {
        if (nodeNo.find(city) == nodeNo.end())
        {
            int index = nodeNo.size();
            nodeNo[city] = index;
            cities.push_back(city);

            if (index >= graph.size())
            {
                graph.resize(index + 1);
                parent.resize(index + 1, -1);
            }
        }
        return nodeNo[city];
    }

    void addEdge(string from, string to, int wt)
    {
        int u = getCityIndex(from);
        int v = getCityIndex(to);

        graph[u].push_back(Edge(v, wt));
        graph[v].push_back(Edge(u, wt));
    }

    vector<int> shortestPath(int src)
    {
        int totalNodes = graph.size();
        vector<int> dist(totalNodes, INT_MAX);

        dist[src] = 0;
        parent[src] = -1;

        priority_queue<pair<int, int>,
                       vector<pair<int, int>>,
                       greater<pair<int, int>>>
            pq;

        pq.push({0, src});

        while (!pq.empty())
        {
            int currDist = pq.top().first;
            int node = pq.top().second;
            pq.pop();

            if (currDist > dist[node])
                continue;

            for (Edge e : graph[node])
            {
                if (dist[node] + e.wt < dist[e.v])
                {
                    dist[e.v] = dist[node] + e.wt;
                    parent[e.v] = node;
                    pq.push({dist[e.v], e.v});
                }
            }
        }

        return dist;
    }

    void printPath(int src, int dest)
    {
        vector<int> path;
        int curr = dest;

        while (curr != -1)
        {
            path.push_back(curr);
            curr = parent[curr];
        }

        reverse(path.begin(), path.end());
        for (auto it : path)
        {
            cout << cities[it] << " ";
        }
        cout << endl;
    }
};

int main()
{
    int n, m;
    cin >> n >> m;

    Dijkstra dj(n);

    for (int i = 0; i < m; i++)
    {
        string from, to;
        int wt;
        cin >> from >> to >> wt;
        dj.addEdge(from, to, wt);
    }

    string srcCity, destCity;
    cin >> srcCity >> destCity;

    int src = dj.getCityIndex(srcCity);
    int dest = dj.getCityIndex(destCity);

    vector<int> dist = dj.shortestPath(src);

    cout << "DISTANCE= " << dist[dest] << endl;
    cout << "PATH= ";
    dj.printPath(src, dest);

    return 0;
}
