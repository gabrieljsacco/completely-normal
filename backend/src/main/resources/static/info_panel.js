const $ = selector => document.querySelector(selector);

let attributes = [];
let fds = [];
let mvds = [];

let selecting = 'none';
let lhs = [];
let rhs = [];

const addAttribute = name => {
    const attributeDiv = document.createElement('div');
    const nameplate = document.createElement('span');
    nameplate.textContent = name;
    attributeDiv.appendChild(nameplate);
    attributeDiv.classList.add('attribute');
    $('.attributes').appendChild(attributeDiv);
    attributeDiv.dataset.name = name
    addColumn(name);

    attributeDiv.addEventListener('contextmenu', event => event.preventDefault());

    attributeDiv.addEventListener('mouseup', function(event) {
        if (event.button == 2) {
            const name = this.dataset.name
            attributes.splice(attributes.indexOf(name), 1);
            $('.attributes').removeChild(this);
            removeColumn(name);
            for (let i = 0; i < mvds.length; i++) {
                const mvd = mvds[i];
                if (mvd[0].includes(name) || mvd[1].includes(name)) {
                    mvds.splice(i,1);
                    for (const child of $('.dependencies').children) {
                        if (child.dataset.id == JSON.stringify(mvd)) {
                            $('.dependencies').removeChild(child);
                        }
                    }
                    i--;
                }
            }
            for (let i = 0; i < fds.length; i++) {
                const fd = fds[i];
                if (fd[0].includes(name) || fd[1].includes(name)) {
                    fds.splice(i,1);
                    for (const child of $('.dependencies').children) {
                        if (child.dataset.id == JSON.stringify(fd)) {
                            $('.dependencies').removeChild(child);
                        }
                    }
                    i--;
                }
            }
        }
    });

    attributeDiv.onclick = function(event) {
        if (![...this.classList].includes('selectable')) return;
        if ([...this.classList].includes('selected')) {
            if (selecting = 'lhs') {
                lhs.splice(lhs.indexOf(name), 1);
            } else if (selecting == 'rhs') {
                rhs.splice(rhs.indexOf(name), 1);
            }
            this.classList.remove('selected');
        } else {
            if (selecting == 'lhs') {
                lhs.push(name);
            } else if (selecting == 'rhs') {
                rhs.push(name);
            }
            this.classList.add('selected');
        }
    }

    attributeDiv.addEventListener('mouseenter', function(event) { highlightColumn(this.dataset.name, 'lightyellow') });

    attributeDiv.addEventListener('mouseleave', function(event) { unhighlightColumn(this.dataset.name) });
}

$('.add-attribute').onclick = () => {
    const name = prompt('Please enter attribute name:');
    if (attributes.includes(name)) {
        alert('Attribute already present.');
        return;
    }
    if (name == null) return;
    if (name.length == 0) {
        alert('Name may not be empty.');
        return;
    }
    attributes.push(name);
    addAttribute(name);
}

$('.add-dependency').onclick = function() {
    if (attributes.length === 0) {
        alert('No attributes present.');
        return;
    }
    for (const child of $('.attributes').children) {
        child.classList.add('selectable');
    }
    this.style.display = 'none';
    for (const button of document.querySelectorAll('.dependency-control')) {
        button.style.display = 'block';
    }
    $('.instructions').textContent = 'Select LHS...';
    selecting = 'lhs';
}

$('.cancel').onclick = () => {
    for (const child of $('.attributes').children) {
        child.classList.add('selectable');
    }
    $('.add-dependency').style.display = 'block';
    for (const button of document.querySelectorAll('.dependency-control')) {
        button.style.display = 'none';
    }
    for (const item of document.querySelectorAll('.selected')) {
        item.classList.remove('selected');
    }
    $('.instructions').textContent = 'Dependencies';
    lhs = [];
    rhs = [];
}

$('.done').onclick = function() {
    for (const item of document.querySelectorAll('.attribute.selected')) {
        item.classList.remove('selected');
    }
    if (selecting == 'lhs') {
        if (lhs.length == 0) {
            alert('LHS must have at least one attribute.');
            return;
        }
        selecting = 'rhs';
        this.innerHTML = 'Done';
        $('.instructions').textContent = 'Select RHS...';
    } else if (selecting == 'rhs') {
        if (rhs.length == 0) {
            alert('RHS must have at least one attribute.');
            return;
        }
        selecting = 'none';
        for (const child of $('.attributes').children) {
            child.classList.remove('selectable');
        }
        $('.add-dependency').style.display = 'block';
        for (const button of document.querySelectorAll('.dependency-control')) {
            button.style.display = 'none';
        }
        lhs.sort()
        rhs.sort()
        this.innerHTML = 'Next';
        $('.instructions').textContent = 'Dependencies';
        for (const mvd of mvds) {
            if (mvd[0].join(',') == lhs.join(',') && mvd[1].join(',') == rhs.join(',')) {
                alert('Dependency already present.');
                lhs = [];
                rhs = [];
                return;
            }
        }
        for (const fd of fds) {
            if (fd[0].join(',') == lhs.join(',') && fd[1].join(',') == rhs.join(',')) {
                alert('Dependency already present.');
                lhs = [];
                rhs = [];
                return;
            }
        }
        const dependencyDiv = document.createElement('div');
        const dependency = document.createElement('span');
        dependency.textContent = lhs.join(', ') + ' ↠ ' + rhs.join(', ');
        dependencyDiv.appendChild(dependency);
        dependencyDiv.classList.add('dependency');
        $('.dependencies').appendChild(dependencyDiv);
        dependencyDiv.dataset.id = JSON.stringify([lhs, rhs])
        mvds.push([lhs, rhs]);
        lhs = [];
        rhs = [];

        dependencyDiv.addEventListener('contextmenu', event => event.preventDefault());

        dependencyDiv.addEventListener('mouseup', function(event) {
            if (event.button == 2) {
                if (![...this.classList].includes('selected')) {
                    for (let i = 0; i < mvds.length; i++) {
                        const mvd = mvds[i];
                        if (JSON.stringify(mvd) == this.dataset.id) {
                            mvds.splice(i,1);
                        }
                    }
                } else {
                    for (let i = 0; i < fds.length; i++) {
                        const fd = fds[i];
                        if (JSON.stringify(fd) == this.dataset.id) {
                            fds.splice(i,1);
                        }
                    }
                }
                unhighlightDependency(JSON.parse(this.dataset.id));
                $('.dependencies').removeChild(this);
            }
        });

        dependencyDiv.onclick = function() {
            const sides = JSON.parse(this.dataset.id);
            if (![...this.classList].includes('selected')) {
                this.classList.add('selected');
                dependency.textContent = sides[0].join(', ') + ' → ' + sides[1].join(', ');
                for (let i = 0; i < mvds.length; i++) {
                    const mvd = mvds[i];
                    if (JSON.stringify(mvd) == this.dataset.id) {
                        mvds.splice(i,1);
                        fds.push(mvd);
                        return;
                    }
                }
            } else {
                this.classList.remove('selected');
                dependency.textContent = sides[0].join(', ') + ' ↠ ' + sides[1].join(', ');
                for (let i = 0; i < fds.length; i++) {
                    const fd = fds[i];
                    if (JSON.stringify(fd) == this.dataset.id) {
                        fds.splice(i,1);
                        mvds.push(fd);
                        return;
                    }
                }
            }
        }

        dependencyDiv.addEventListener('mouseenter', function() { highlightDependency(JSON.parse(this.dataset.id)) });

        dependencyDiv.addEventListener('mouseleave', function() { unhighlightDependency(JSON.parse(this.dataset.id)) });
    }
}