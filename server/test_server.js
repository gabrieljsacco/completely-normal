const http = require('http');
const fs = require('fs');

const index = fs.readFileSync('index.html', { 'encoding': 'utf-8' });

const server = http.createServer((req, res) => {
    if (req.url == '/input' && req.method == 'POST') {
        let body = '';

        req.on('data', chunk => {
            body += chunk.toString();
        });

        req.on('end', () => {
            // console.log('Request body: ' + body);

            res.statusCode = 200;
            res.end(JSON.stringify([['a','b','c'],[1,2,3],['cheeseName','cheeseAge','cheesePrice','cheeseFlavor'],['id','name'],['id','job']]));
        });
    } else {
        if (req.url == '/') req.url = '/index.html';
        try {
            const file = fs.readFileSync('.' + req.url);
            res.statusCode = 200;
            res.end(file);
        } catch (err) {
            res.statusCode = 404;
            res.end('file not found');
        }
    }
});

server.listen(8080, 'localhost', () => console.log('listening!'));