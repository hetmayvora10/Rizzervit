let data = null;

async function fetchTheaters() {
    try {
        const response = await fetch('/theaters');
        data = await response.json();
    } catch (error) {
        console.error('Error fetching theaters:', error);
    }
}

document.addEventListener('DOMContentLoaded', () => {
    const locationElement = document.getElementById("location");
    const theatersElement = document.getElementById("theaters");
    const dateInput = document.getElementById('date');

    // Set the min attribute of the date input to today's date
    const today = new Date().toISOString().split('T')[0];
    dateInput.setAttribute('min', today);

    locationElement.addEventListener('change', async () => {
        const selectedLocation = locationElement.value.trim().toLowerCase();
        await fetchTheaters();
        theatersElement.innerHTML = '';
        data.forEach(element => {
            if (element.city.trim().toLowerCase() === selectedLocation) {
                const option = document.createElement("option");
                option.value = element.name;
                option.textContent = element.name;
                theatersElement.appendChild(option);
            }
        });
    });

    restoreFormData();
});

function MyOnClickFn(){
    saveFormData();
    document.location.href="http://localhost:8080/selectseats.html";
    // need to change the URL to the correct page
}

function MyonClickFn(){
    saveFormData();
    document.location.href="http://localhost:8080/ticketpopup.html";
    // need to change the URL to the correct page
}

function saveFormData() {
    sessionStorage.setItem('time', document.getElementById('time').value);
    sessionStorage.setItem('date', document.getElementById('date').value);
    sessionStorage.setItem('quantity', document.getElementById('quantity').value);
    sessionStorage.setItem('location', document.getElementById('location').value);
    sessionStorage.setItem('theater', document.getElementById('theaters').value);
}


function restoreFormData() {
    if (sessionStorage.getItem('time')) {
        document.getElementById('time').value = sessionStorage.getItem('time');
    }
    if (sessionStorage.getItem('date')) {
        document.getElementById('date').value = sessionStorage.getItem('date');
    }
    if (sessionStorage.getItem('quantity')) {
        document.getElementById('quantity').value = sessionStorage.getItem('quantity');
    }
    if (sessionStorage.getItem('location')) {
        document.getElementById('location').value = sessionStorage.getItem('location');
    }
    if (sessionStorage.getItem('theater')) {
        document.getElementById('theaters').value = sessionStorage.getItem('theater'); 
        // reference below
    }
}

document.addEventListener('DOMContentLoaded', () => {
    const urlParams = new URLSearchParams(window.location.search);
    const seats = urlParams.get('seats');
    if (seats) {
        const seatsInput = document.getElementById('seats');
        seatsInput.value = seats;
    }
});

document.addEventListener('DOMContentLoaded', () => {
    const urlParams = new URLSearchParams(window.location.search);
    const quantity = urlParams.get('quantity');

    if (quantity) {
        const quantityInput = document.getElementById('quantity');
        quantityInput.value = quantity; // Populate the quantity field with the selected value
    }
});

// sessionStorage is similar to localStorage ; 
// the difference is that while data in localStorage doesn't expire, 
// data in sessionStorage is cleared when the page session ends. 
// Whenever a document is loaded in a particular tab in the browser, 
// a unique page session gets created and assigned to that particular tab.