// Exercise 1 : JavaScript Basics & Setup

console.log("Welcome to the Community Portal");

window.addEventListener("load", function () {
    alert("Page loaded successfully");
});

// Exercise 2 : Syntax, Data Types and Operators

const eventName = "Community Sports Meet";
const eventDate = "15-08-2026";
let availableSeats = 50;

console.log(
    `Event: ${eventName}, Date: ${eventDate}, Seats: ${availableSeats}`
);

availableSeats--;
console.log(`Remaining Seats: ${availableSeats}`);

// Exercise 3 : Conditionals, Loops and Error Handling

const events = [
    { name: "Music Fest", seats: 10, upcoming: true },
    { name: "Old Event", seats: 20, upcoming: false }
];

events.forEach(event => {

    if (event.upcoming && event.seats > 0) {
        console.log(event.name);
    }
});

try {

    let seats = 0;

    if (seats <= 0) {
        throw new Error("No seats available");
    }

} catch (error) {

    console.log(error.message);
}

// Exercise 4 : Functions, Scope, Closures, Higher Order Functions

function addEvent(name) {
    console.log(`${name} added`);
}

function registerUser(userName) {
    console.log(`${userName} registered`);
}

function filterEventsByCategory(events, callback) {
    return callback(events);
}

function registrationCounter() {

    let count = 0;

    return function () {
        count++;
        return count;
    };
}

const counter = registrationCounter();
console.log(counter());

// Exercise 5 : Objects and Prototypes

function Event(name, seats) {

    this.name = name;
    this.seats = seats;
}

Event.prototype.checkAvailability = function () {

    return this.seats > 0;
};

const event1 = new Event("Workshop", 20);

console.log(event1.checkAvailability());

Object.entries(event1).forEach(([key, value]) => {
    console.log(key, value);
});

// Exercise 6 : Arrays and Methods

let communityEvents = [];

communityEvents.push("Music Event");

const musicEvents =
    communityEvents.filter(
        event => event.includes("Music")
    );

const formattedEvents =
    communityEvents.map(
        event => `Workshop on ${event}`
    );

console.log(musicEvents);
console.log(formattedEvents);

// Exercise 7 : DOM Manipulation

const heading =
    document.querySelector("h1");

const card =
    document.createElement("div");

card.textContent =
    "New Community Event";

document.body.appendChild(card);

// Exercise 8 : Event Handling

function registerEvent() {
    alert("Registration Successful");
}

function filterCategory() {
    console.log("Category Changed");
}

document.addEventListener(
    "keydown",
    function (event) {
        console.log(event.key);
    }
);

// Exercise 9 : Async JS, Promises and Async Await

fetch("https://jsonplaceholder.typicode.com/posts")
    .then(response => response.json())
    .then(data => console.log(data))
    .catch(error => console.log(error));

async function loadEvents() {

    try {

        const response =
            await fetch(
                "https://jsonplaceholder.typicode.com/posts"
            );

        const data =
            await response.json();

        console.log(data);

    } catch (error) {

        console.log(error);
    }
}

loadEvents();

// Exercise 10 : Modern JavaScript Features

const sampleEvent = {
    name: "Sports Meet",
    category: "Sports"
};

const { name, category } =
    sampleEvent;

console.log(name);
console.log(category);

const copiedEvents =
    [...communityEvents];

// Exercise 11 : Working with Forms

const form =
    document.getElementById(
        "registrationForm"
    );

if (form) {

    form.addEventListener(
        "submit",
        function (event) {

            event.preventDefault();

            const userName =
                this.elements[0].value;

            const email =
                this.elements[1].value;

            if (
                userName === "" ||
                email === ""
            ) {
                alert(
                    "Please fill all fields"
                );
            }
        }
    );
}

// Exercise 12 : AJAX and Fetch API

const userData = {
    name: "Sabarish",
    email: "sample@email.com"
};

setTimeout(() => {

    fetch(
        "https://jsonplaceholder.typicode.com/posts",
        {
            method: "POST",
            headers: {
                "Content-Type":
                    "application/json"
            },
            body: JSON.stringify(userData)
        }
    )
        .then(response => response.json())
        .then(data => console.log(data))
        .catch(error => console.log(error));

}, 2000);

// Exercise 13 : Debugging and Testing

console.log("Form Submitted");

console.log("Checking Event Data");

console.log("Checking API Response");

// Exercise 14 : jQuery and JS Frameworks


/*$(document).ready(function () {

    $('#registerBtn').click(function () {

        $('.eventCard').fadeOut();
        $('.eventCard').fadeIn();
    });
});*/


/*
Benefit of React/Vue:
Reusable components make large
applications easier to maintain.
*/