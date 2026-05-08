const API = "http://localhost:8084/notes";

async function fetchNotes() {

    const response = await fetch(API);
    const notes = await response.json();

    const notesDiv = document.getElementById("notes");

    notesDiv.innerHTML = "";

    notes.forEach(note => {

        notesDiv.innerHTML += `
            <div class="note">
                <h3>${note.title}</h3>
                <p>${note.content}</p>

                <button onclick="deleteNote(${note.id})">
                    Delete
                </button>
            </div>
        `;
    });
}

async function addNote() {

    const title = document.getElementById("title").value;
    const content = document.getElementById("content").value;

    console.log(title);
    console.log(content);

    const response = await fetch(API, {

        method: "POST",

        headers: {
            "Content-Type": "application/json"
        },

        body: JSON.stringify({
            title: title,
            content: content
        })
    });

    console.log(response);

    fetchNotes();
}

async function deleteNote(id) {

    await fetch(`${API}/${id}`, {
        method: "DELETE"
    });

    fetchNotes();
}

fetchNotes();