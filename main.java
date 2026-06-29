const books = [

/* ===== FANTASY ===== */
{title:"Harry Potter 1",author:"J.K. Rowling",category:"Fantasy",image:"https://covers.openlibrary.org/b/id/7984916-L.jpg",link:"https://www.amazon.com/s?k=harry+potter"},
{title:"The Hobbit",author:"J.R.R. Tolkien",category:"Fantasy",image:"https://covers.openlibrary.org/b/id/6979861-L.jpg",link:"https://www.amazon.com/s?k=the+hobbit"},
{title:"Mistborn",author:"Brandon Sanderson",category:"Fantasy",image:"https://covers.openlibrary.org/b/id/9251230-L.jpg",link:"https://www.amazon.com/s?k=mistborn"},
{title:"The Name of the Wind",author:"Patrick Rothfuss",category:"Fantasy",image:"https://covers.openlibrary.org/b/id/8231996-L.jpg",link:"https://www.amazon.com/s?k=name+of+the+wind"},

/* ===== HORROR ===== */
{title:"IT",author:"Stephen King",category:"Horror",image:"https://covers.openlibrary.org/b/id/8228691-L.jpg",link:"https://www.amazon.com/s?k=it+stephen+king"},
{title:"Dracula",author:"Bram Stoker",category:"Horror",image:"https://covers.openlibrary.org/b/id/8231856-L.jpg",link:"https://www.amazon.com/s?k=dracula"},
{title:"Bird Box",author:"Josh Malerman",category:"Horror",image:"https://covers.openlibrary.org/b/id/8101356-L.jpg",link:"https://www.amazon.com/s?k=bird+box"},
{title:"The Haunting of Hill House",author:"Shirley Jackson",category:"Horror",image:"https://covers.openlibrary.org/b/id/8235116-L.jpg",link:"https://www.amazon.com/s?k=hill+house"},

/* ===== ROMANCE ===== */
{title:"Pride and Prejudice",author:"Jane Austen",category:"Romance",image:"https://covers.openlibrary.org/b/id/8091016-L.jpg",link:"https://www.amazon.com/s?k=pride+and+prejudice"},
{title:"The Notebook",author:"Nicholas Sparks",category:"Romance",image:"https://covers.openlibrary.org/b/id/10500558-L.jpg",link:"https://www.amazon.com/s?k=the+notebook"},
{title:"Me Before You",author:"Jojo Moyes",category:"Romance",image:"https://covers.openlibrary.org/b/id/8232222-L.jpg",link:"https://www.amazon.com/s?k=me+before+you"},
{title:"Fault in Our Stars",author:"John Green",category:"Romance",image:"https://covers.openlibrary.org/b/id/8225333-L.jpg",link:"https://www.amazon.com/s?k=fault+in+our+stars"},

/* ===== MYSTERY ===== */
{title:"Gone Girl",author:"Gillian Flynn",category:"Mystery",image:"https://covers.openlibrary.org/b/id/8235116-L.jpg",link:"https://www.amazon.com/s?k=gone+girl"},
{title:"Murder on Orient Express",author:"Agatha Christie",category:"Mystery",image:"https://covers.openlibrary.org/b/id/8235084-L.jpg",link:"https://www.amazon.com/s?k=orient+express"},
{title:"The Silent Patient",author:"Alex Michaelides",category:"Mystery",image:"https://covers.openlibrary.org/b/id/8240000-L.jpg",link:"https://www.amazon.com/s?k=silent+patient"},
{title:"Girl with Dragon Tattoo",author:"Stieg Larsson",category:"Mystery",image:"https://covers.openlibrary.org/b/id/8233333-L.jpg",link:"https://www.amazon.com/s?k=dragon+tattoo"},

/* ===== SCI-FI ===== */
{title:"Dune",author:"Frank Herbert",category:"Sci-Fi",image:"https://covers.openlibrary.org/b/id/8101356-L.jpg",link:"https://www.amazon.com/s?k=dune"},
{title:"The Martian",author:"Andy Weir",category:"Sci-Fi",image:"https://covers.openlibrary.org/b/id/8370226-L.jpg",link:"https://www.amazon.com/s?k=the+martian"},
{title:"Ender's Game",author:"Orson Scott Card",category:"Sci-Fi",image:"https://covers.openlibrary.org/b/id/8167890-L.jpg",link:"https://www.amazon.com/s?k=enders+game"},
{title:"Ready Player One",author:"Ernest Cline",category:"Sci-Fi",image:"https://covers.openlibrary.org/b/id/8234444-L.jpg",link:"https://www.amazon.com/s?k=ready+player+one"}

];

/* DISPLAY BOOKS */
function displayBooks(list){
const container = document.getElementById("booksContainer");
container.innerHTML="";

list.forEach(book=>{
container.innerHTML += `
<div class="book-card">
<img src="${book.image}">
<h3>${book.title}</h3>
<p>${book.author}</p>
<p>${book.category}</p>
<a class="buy-btn" href="${book.link}" target="_blank">Buy</a>
</div>`;
});
}

/* FILTER */
function filterBooks(category){
if(category==="all"){
displayBooks(books);
return;
}
displayBooks(books.filter(b=>b.category===category));
}

/* SEARCH */
function searchBooks(){
let val = document.getElementById("searchInput").value.toLowerCase();

displayBooks(
books.filter(b =>
b.title.toLowerCase().includes(val) ||
b.author.toLowerCase().includes(val)
)
);
}

/* INIT */
displayBooks(books);