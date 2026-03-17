<a href="/admin/create">Add Post</a>

<c:forEach var="p" items="${posts}">
    <h3>${p.title}</h3>

    <a href="/admin/edit/${p.id}">Edit</a>
    <a href="/admin/delete/${p.id}">Delete</a>
</c:forEach>