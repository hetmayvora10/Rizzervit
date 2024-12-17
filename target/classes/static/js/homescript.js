let map;
let marker;
let geocoder;
let initial_location;
let directionsService;
let directionsRenderer;

async function initMap() {
    modal.style.display = "none";
    const initialLocation = { lat: 49.2827, lng: -123.1207 };
    map = new google.maps.Map(document.getElementById("map"), {
        center: initialLocation,
        zoom: 12,
        mapId: "c5766b180a4fbda5"
    });

    geocoder = new google.maps.Geocoder();
    directionsService = new google.maps.DirectionsService();  // Initialize DirectionsService
    directionsRenderer = new google.maps.DirectionsRenderer();  // Initialize DirectionsRenderer
    directionsRenderer.setMap(map);  // Set the map for the renderer

    marker = new google.maps.Marker({
        position: initialLocation,
        map: map,
        title: "Drag me!"
    });

    map.addListener('click', function(event) {
        marker.setPosition(event.latLng);  // Update marker position
        initial_location = event.latLng;
        getAddress(event.latLng);
        getCity(event.latLng);
        directionsRenderer.setDirections({ routes: [] });
    });

    marker.addListener('gmp-click', function(event) {
        marker.setPosition(event.latLng);
        initial_location = event.latLng;
        getAddress(event.latLng);
        getCity(event.latLng);
        directionsRenderer.setDirections({ routes: [] });
    });

    // Function to get address and city for the clicked position
    function getAddress(latLng) {
        geocoder.geocode({ location: latLng }, function(results, status) {
            if (status === "OK" && results[0]) {
                document.getElementById("location").value = results[0].formatted_address;
            } else {
                document.getElementById("location").value = "No results found";
            }
        });
    }

    function getCity(latLng) {
        geocoder.geocode({ location: latLng }, function(results, status) {
            if (status === "OK" && results[0]) {
                const addressComponents = results[0].address_components;
                let city = "";
                for (let i = 0; i < addressComponents.length; i++) {
                    if (addressComponents[i].types.includes("locality")) {
                        city = addressComponents[i].long_name;
                        break;
                    }
                }
                document.querySelector('.reg').innerHTML = city || "Undefined";
            } else {
                document.querySelector('.reg').innerHTML = "Undefined";
            }
        });
    }

    // Location search button listener
    button = document.querySelector('.location_search_btn');
    button.addEventListener('click', () => {
        const address = document.getElementById("location").value;
        if (!address) {
            alert("Please enter a location.");
            return;
        }

        geocoder.geocode({ address: address }, (results, status) => {
            if (status === "OK" && results[0]) {
                const newLocation = results[0].geometry.location;
                marker.setPosition(newLocation);
                initial_location = newLocation;
                map.panTo(newLocation);
                map.setZoom(14);
                getAddress(newLocation);
                getCity(newLocation);
            } else {
                alert("Location not found: " + status);
            }
        });
    });

    // Show on map button listener
    let get_theater_onmaps = document.getElementById("show-on-map-button");
    get_theater_onmaps.addEventListener('click', () => {
        const theateraddress = (document.querySelector(".theater-info-location").innerHTML).split(":");
        if (!theateraddress[1]) {
            alert("Please enter a location.");
            return;
        }

        geocoder.geocode({ address: theateraddress[1].trim() }, (results, status) => {
            if (status === "OK" && results[0]) {
                const newLocation = results[0].geometry.location;
                marker.setPosition(newLocation);
                map.panTo(newLocation);
                map.setZoom(14);
                getAddress(newLocation);
                getCity(newLocation);

                // Now that we have the destination, let's get directions
                if (initial_location) {
                    calculateAndDisplayRoute(initial_location, newLocation);
                    fetchTravelTimes(initial_location, newLocation);
                }

                document.getElementById('modal3').style.display = "none";
                document.getElementById('modal2').style.display = "none";
                document.getElementById('travel-modal').style.display = "flex";
            } else {
                alert("Location not found: " + status);
            }
        });
    });
}

// Function to calculate and display the route
function calculateAndDisplayRoute(start, end) {
    directionsService.route(
        {
            origin: start, // Starting point
            destination: end, // Ending point
            travelMode: google.maps.TravelMode.DRIVING // Travel mode: Driving
        },
        (response, status) => {
            if (status === "OK") {
                directionsRenderer.setDirections(response); // Display the directions on the map
            } else {
                alert("Directions request failed due to: " + status);
            }
        }
    );
}

// Fetch travel times for car, walking, and transit
function fetchTravelTimes(start, end) {
    const modes = ["DRIVING", "WALKING", "TRANSIT"];
    document.getElementById("travel-modal").style.display = "block";

    modes.forEach((mode) => {
        directionsService.route(
            {
                origin: start,
                destination: end,
                travelMode: google.maps.TravelMode[mode],
            },
            (response, status) => {
                if (status === "OK") {
                    const duration = response.routes[0].legs[0].duration.text;
                    if (mode === "DRIVING") document.getElementById("car-time").innerText = duration+"  ";
                    if (mode === "WALKING") document.getElementById("walking-time").innerText = duration+"  ";
                    if (mode === "TRANSIT") document.getElementById("transit-time").innerText = duration+"  ";
                    document.getElementById("travel-modal").style.display = "block"; 
                } else {
                    if (mode === "DRIVING") document.getElementById("car-time").innerText = "Unavailable";
                    if (mode === "WALKING") document.getElementById("walking-time").innerText = "Unavailable";
                    if (mode === "TRANSIT") document.getElementById("transit-time").innerText = "Unavailable";
                    document.getElementById("travel-modal").style.display = "block"; 
                }
            }
        );
    });
}

// Function to calculate and display the route
function calculateAndDisplayRoute(start, end) {
    directionsService.route(
        {
            origin: start, // Starting point
            destination: end, // Ending point
            travelMode: google.maps.TravelMode.DRIVING // Travel mode: Driving
        },
        (response, status) => {
            if (status === "OK") {
                directionsRenderer.setDirections(response); // Display the directions on the map
            } else {
                alert("Directions request failed due to: " + status);
            }
        }
    );
}

window.onload = function() {
    
    initMap();
} 


  document.addEventListener('DOMContentLoaded', () => {
    const scrollElements = document.querySelectorAll('.scroll-in');

    const elementInView = (el, dividend = 1) => {
        const elementTop = el.getBoundingClientRect().top;
        return (
            elementTop <=
            (window.innerHeight || document.documentElement.clientHeight) / dividend
        );
    };

    const displayScrollElement = (element) => {
        element.classList.add('active');
    };

    const hideScrollElement = (element) => {
        element.classList.remove('active');
    };

    const handleScrollAnimation = () => {
        scrollElements.forEach((el) => {
            if (elementInView(el, 1.25)) {
                displayScrollElement(el);
            } else {
                hideScrollElement(el);
            }
        });
    };

    window.addEventListener('scroll', () => {
        handleScrollAnimation();
    });
});


let data = null;
let array=[];


async function fetchTheaters() {
    try {
        const response = await fetch('/theaters');
        data = await response.json();
        
    } catch (error) {
        console.error('Error fetching theaters:', error);
    }
}



function openNav() {
    document.getElementById("myOverlay").style.width = "400px"; 
  }
  
  function closeNav() {
    document.getElementById("myOverlay").style.width = "0";
  }
  
//carousel

const carousel = document.querySelector('.carousel');
const prevBtn = document.querySelector('.prev-btn');
const nextBtn = document.querySelector('.next-btn');
const items = document.querySelectorAll('.carousel-item');

let currSlide = 0;
const slidesLength = items.length; 

function update() {
    items.forEach(item => {
        item.style.display = 'none';
    });
    items[currSlide].style.display = 'block';
    items.forEach((item, index) => {
        item.classList.remove('selected');
        if (index === currSlide) {
            item.classList.add('selected');
        }
    });
}

prevBtn.addEventListener('click', () => {
    currSlide = (currSlide === 0) ? slidesLength - 1 : currSlide - 1;
    update();
});

const clickEvent = new Event("click");
nextBtn.addEventListener('click', () => {
    currSlide = (currSlide === slidesLength - 1) ? 0 : currSlide + 1;
    update();
});
nextBtn.dispatchEvent(clickEvent);
const modal = document.getElementById("modal");
modal.style.display='none';
const openOverlayButton = document.querySelector(".reg");
openOverlayButton.addEventListener("click", function() {
  modal.style.display = "flex"; 
});

window.addEventListener("click", function(event) {
    if (event.target === modal) {
      modal.style.display = "none"; 
      travelmodal.style.display = "none"; 
    }
  });

const travelmodal = document.getElementById('travel-modal');
travelmodal.style.display = "none"; 
window.addEventListener("click", function(event) {
    if (event.target === travelmodal) {
      travelmodal.style.display = "none"; 
    }
  });



const modal2= document.getElementById("modal2");
modal2.style.display="none";
const openOverlayButton2 = document.getElementById("showTheaterList");
openOverlayButton2.addEventListener("click", function() {
    let count=0;
  modal2.style.display = "flex"; 
  const modal3 = document.getElementById("modal3");
  modal3.style.display = "none";
      const theaterItems = document.querySelectorAll(".theater-name");
      const regValue = document.querySelector(".reg").innerHTML;
  
      theaterItems.forEach(item => {
          item.style.display="flex";
          const theaterName = item.getAttribute("id").replace("theater-", "");
          if (theaterName.toLowerCase().trim() !== regValue.toLowerCase().trim()) {
              console.log(theaterName,"=",regValue , "is",theaterName.toLowerCase().trim() !== regValue.toLowerCase().trim())
              item.style.display = "none"; 
          }
          else{
            count=+1;
          }

          (document.querySelector(".No-theater-Found")).style.display="none";
      });
      if(count==0)
      {
        (document.querySelector(".No-theater-Found")).style.display="flex";
        
      }
  
  theaterItems.forEach((item) => {
    item.addEventListener("click", function() {
        fetchTheaters().then(() => {
            modal3.style.display = "flex";
            let selectedTheater;
            let found = false;

            data.forEach(theater => {
                
                if (theater.name.trim() == item.textContent.trim()) {       
                    selectedTheater = theater;
                    found = true;
                }
            });
            
            if (found) {
                const theaterNameHtml = document.querySelector(".theater-info-heading");
                theaterNameHtml.textContent = selectedTheater.name;

                const theaterImageHtml = document.querySelector(".theater-info-image");
                theaterImageHtml.src = selectedTheater.imageURL;

                const theaterLocationHtml = document.querySelector(".theater-info-location");
                theaterLocationHtml.textContent = "Location: "+selectedTheater.location;

                const theaterTagsHtml=document.querySelector(".theater-info-Tags");
                theaterTagsHtml.textContent="Tags: "+selectedTheater.tags;
            } else {
                console.log("Theater not found in the fetched data.");
            }
        });
    });
});

window.addEventListener("click", function(event) {
    if (event.target === modal3) {
      modal3.style.display = "none"; 
    }
  });
});

window.addEventListener("click", function(event) {
    if (event.target === modal2) {
      modal2.style.display = "none"; 
    }
  });

 

const modal5= document.getElementById("modal5");
modal5.style.display="none";
const openOverlayButton5 = document.getElementById("addMovieButton");
openOverlayButton5.addEventListener("click", function() {
  modal5.style.display = "flex"; 
});

const modal6= document.getElementById("modal6");
modal6.style.display="none";
const openOverlayButton6 = document.getElementById("addConcertButton");
openOverlayButton6.addEventListener("click", function() {

    const locationElement = document.getElementById("concertLocation");
    const theatersElement = document.getElementById("concertLocationTheater");
    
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
    
  modal6.style.display = "flex"; 
});

const modal7= document.getElementById("modal7");
modal7.style.display="none";
const openOverlayButton7 = document.getElementById("addSportButton");
openOverlayButton7.addEventListener("click", function() {
    const locationElement = document.getElementById("sportlocation");
const theatersElement = document.getElementById("sportlocationselector");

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
    
  modal7.style.display = "flex"; 
});


const modal4= document.getElementById("modal4");
modal4.style.display="none";
const openOverlayButton4 = document.getElementById("addTheaterButton");
openOverlayButton4.addEventListener("click", function() {
  modal4.style.display = "flex"; 
});



update();

function saveFormData() {
    sessionStorage.setItem('theater', document.getElementById('theaters').value);
}

