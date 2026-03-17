<form action="/admin/save" method="post">
    <input type="hidden" name="id" value="${post.id}"/>

    <input name="title" placeholder="Title" value="${post.title}"/>

    <textarea name="content">${post.content}</textarea>

    <input name="tags" placeholder="Tags" value="${post.tags}"/>

    <input name="status" placeholder="1:Draft 2:Published" value="${post.status}"/>

    <button type="submit">Save</button>
</form>