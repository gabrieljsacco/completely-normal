$('.submit').onclick = async () => {
    const response = await fetch('http://localhost:8080/input', {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify([attributes, fds, mvds]),
    });
    const relations = await response.json();

    const relationContainer = $('.response-container');
    while ([...relationContainer.children].length > 1) {
        relationContainer.removeChild(relationContainer.children[1]);
    }
    for (const relation of relations) {
        createRelation(relation.attributes);
    }
    relationContainer.style.display = 'flex';
    window.scrollTo({ top: document.body.scrollHeight, behavior: 'smooth' })
}

const createRelation = attributes => {
    const relation = document.createElement('div');
    relation.classList.add('split-relation');
    for (const attrib of attributes) {
        const column = document.createElement('div');
        column.classList.add('column');
        const header = document.createElement('header');
        header.classList.add('header');
        const body = document.createElement('body');
        body.classList.add('body');
        column.appendChild(header);
        column.appendChild(body);
        const columnName = document.createElement('span');
        columnName.textContent = attrib;
        columnName.classList.add('column-name');
        header.appendChild(columnName);
        relation.appendChild(column);
    }
    $('.response-container').appendChild(relation);
}