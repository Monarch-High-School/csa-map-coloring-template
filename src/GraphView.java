import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/** Supplied. Draws the actual objects reachable from the student's start node. */
public final class GraphView {
    private GraphView() { }
    private static String escape(String text) {
        return text.replace("&", "&amp;").replace("<", "&lt;").replace(">", "&gt;")
            .replace("\"", "&quot;");
    }
    public static void write(MAP map, String filename, String message) throws Exception {
        String[] colors = {"#ffffff", "#005E8C", "#CC9600", "#B32E00", "#737373"};
        StringBuilder svg = new StringBuilder();
        StringBuilder table = new StringBuilder();
        int count = map.getNodeCount(), edgeCount = 0;
        double[] x = new double[count], y = new double[count];
        for (int i = 0; i < count; i++) {
            double angle = 2 * Math.PI * i / Math.max(1, count) - Math.PI / 2;
            x[i] = 500 + 355 * Math.cos(angle); y[i] = 390 + 310 * Math.sin(angle);
        }
        for (int i = 0; i < count; i++) {
            Node node = map.getNode(i);
            table.append("<tr><th scope='row'>").append(escape(node.getName())).append("</th><td>")
                .append(node.getColor()).append("</td><td>");
            for (int j = 0; j < node.getNeighborCount(); j++) {
                if (j > 0) table.append(", ");
                Node neighbor = node.getNeighbor(j);
                table.append(escape(neighbor.getName()));
                int index = -1;
                for (int k = 0; k < count; k++) if (map.getNode(k) == neighbor) index = k;
                if (index > i) {
                    edgeCount++;
                    boolean conflict = node.getColor() > 0 && node.getColor() == neighbor.getColor();
                    svg.append("<line data-a='").append(i).append("' data-b='").append(index)
                        .append("' x1='").append(x[i]).append("' y1='").append(y[i])
                        .append("' x2='").append(x[index]).append("' y2='").append(y[index])
                        .append("' stroke='").append(conflict ? "#C00000" : "#52616b")
                        .append("' stroke-width='").append(conflict ? "5" : "2").append("'/>");
                }
            }
            table.append("</td></tr>");
        }
        for (int i = 0; i < count; i++) {
            Node node = map.getNode(i);
            svg.append("<g class='node' data-id='").append(i).append("' transform='translate(")
                .append(x[i]).append(",").append(y[i]).append(")'><circle r='29' fill='")
                .append(colors[node.getColor()]).append("' stroke='#1e1f1d' stroke-width='2'/>")
                .append("<text text-anchor='middle' dy='-2' fill='")
                .append(node.getColor() == 0 ? "#1e1f1d" : "#ffffff").append("'>")
                .append(escape(node.getName())).append("</text><text class='color' text-anchor='middle' dy='17' fill='")
                .append(node.getColor() == 0 ? "#1e1f1d" : "#ffffff").append("'>")
                .append(node.getColor()).append("</text></g>");
        }
        if (count == 0) svg.append("<text x='500' y='390' text-anchor='middle'>No nodes yet. Complete MapDriver.build.</text>");
        String html = """
            <!doctype html><html lang="en"><meta charset="utf-8">
            <meta name="viewport" content="width=device-width,initial-scale=1">
            <title>Map Coloring: constructed graph</title>
            <style>
            body{font:18px Arial,sans-serif;color:#1e1f1d;background:white;margin:28px auto;max-width:1250px;padding:0 20px}
            h1{font-size:30px}p{line-height:1.5}.columns{display:grid;grid-template-columns:minmax(0,2fr) minmax(240px,1fr);gap:28px}
            svg{width:100%;border:1px solid #bbc4c9;touch-action:none}svg text{font:18px Arial}.color{font-size:12px}
            .node{cursor:grab}.node:active{cursor:grabbing}table{border-collapse:collapse;width:100%;font-size:16px}
            th,td{text-align:left;padding:8px;border-bottom:1px solid #ccd2d5;overflow-wrap:anywhere}
            button{font:inherit;background:white;border:1px solid #52616b;padding:8px 14px;cursor:pointer}
            @media(max-width:760px){.columns{display:block}}
            </style>
            <h1>Constructed graph</h1>
            """
            + "<p id='status'>" + escape(message) + "</p><p id='counts'>" + count + " nodes, " + edgeCount
            + " edges. Color 0 means uncolored. Red edges show a color conflict.</p>"
            + "<p>Drag nodes to inspect connections. Compare the neighbor table with your file and paper map. "
            + "Graph position does not represent geographic position.</p><button onclick='location.reload()'>Reload after running Java</button>"
            + "<div class='columns'><svg id='graph' role='img' aria-label='Graph built from Node objects' viewBox='0 0 1000 780'>"
            + svg + "</svg><section><h2>Actual neighbors</h2><table><thead><tr><th>Node</th><th>Color</th><th>Neighbors</th>"
            + "</tr></thead><tbody>" + table + "</tbody></table></section></div>"
            + """
            <script>
            const svg=document.querySelector('svg');let active=null;
            function point(event){const p=svg.createSVGPoint();p.x=event.clientX;p.y=event.clientY;return p.matrixTransform(svg.getScreenCTM().inverse());}
            svg.addEventListener('pointerdown',event=>{const g=event.target.closest('.node');if(!g)return;active=g;svg.setPointerCapture(event.pointerId);});
            svg.addEventListener('pointermove',event=>{if(!active)return;const p=point(event),id=active.dataset.id;active.setAttribute('transform',`translate(${p.x},${p.y})`);
              for(const line of svg.querySelectorAll('line')){if(line.dataset.a===id){line.setAttribute('x1',p.x);line.setAttribute('y1',p.y);}if(line.dataset.b===id){line.setAttribute('x2',p.x);line.setAttribute('y2',p.y);}}});
            function release(){active=null;}svg.addEventListener('pointerup',release);svg.addEventListener('pointercancel',release);svg.addEventListener('lostpointercapture',release);
            </script></html>
            """;
        Path path = Path.of(filename);
        Files.createDirectories(path.toAbsolutePath().getParent());
        Files.writeString(path, html, StandardCharsets.UTF_8);
    }
}
