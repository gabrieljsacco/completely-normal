const addColumn = name => {
    const columnDiv = document.createElement('div');
    columnDiv.classList.add('column');
    columnDiv.dataset.name = name;
    const columnHeader = document.createElement('div');
    const columnBody = document.createElement('div');
    columnHeader.classList.add('header');
    columnBody.classList.add('body');
    columnDiv.appendChild(columnHeader);
    columnDiv.appendChild(columnBody);
    const columnName = document.createElement('span');
    columnName.classList.add('column-name');
    columnName.textContent = name;
    columnHeader.appendChild(columnName);
    $('.relation').appendChild(columnDiv);
    $('.submit').style.display = 'block';
}

const removeColumn = name => {
    for (const child of $('.relation').children) {
        if (child.dataset.name == name) {
            $('.relation').removeChild(child);
            if ([...$('.relation').children].length == 0) {
                $('.submit').style.display = 'none';
            }
            return;
        }
    }
}

const highlightColumn = (name, color) => {
    for (const child of $('.relation').children) {
        if (child.dataset.name == name) {
            child.style.backgroundColor = color;
            return;
        }
    }
}

const unhighlightColumn = name => {
    for (const child of $('.relation').children) {
        if (child.dataset.name == name) {
            child.style.backgroundColor = '';
            return;
        }
    }
}

const highlightDependency = dependency => {
    for (const attrib of dependency[0]) {
        if (dependency[1].includes(attrib)) {
            highlightColumn(attrib, 'plum');
        } else {
            highlightColumn(attrib, 'pink');
        }
    }
    for (const attrib of dependency[1]) {
        if (!dependency[0].includes(attrib)) {
            highlightColumn(attrib, 'lightskyblue');
        }
    }
}

const unhighlightDependency = dependency => {
    for (const attrib of dependency[0]) {
        unhighlightColumn(attrib);
    }
    for (const attrib of dependency[1]) {
        unhighlightColumn(attrib);
    }
}