from rest_framework.decorators import api_view
from rest_framework.response import Response

from articles.models import Article
from articles.serializers import ArticleSerializer


@api_view(['GET'])
def article_list(request):
    ttl = request.GET.get('ttl')

    if ttl:
        articles = Article.objects.filter(title__icontains=ttl)
    else:
        articles = Article.objects.all()
    serializer = ArticleSerializer(articles, many=True)
    return Response(serializer.data)


@api_view(['GET'])
def view_article(request, pk):
    try:
        article = Article.objects.get(id=pk)
        serializer = ArticleSerializer(article, many=False)
        return Response(serializer.data)
    except Article.DoesNotExist:
        return Response(status=404)


@api_view(['POST'])
def add_article(request):
    serializer = ArticleSerializer(data=request.data)
    if serializer.is_valid():
        serializer.save()
        return Response(serializer.data, status=201)
    return Response(serializer.errors, status=400)


@api_view(['PUT', 'PATCH'])
def update_article(request, pk):
    try:
        article = Article.objects.get(id=pk)
        serializer = ArticleSerializer(instance=article, data=request.data)
        if serializer.is_valid():
            serializer.save()
            return Response(serializer.data)
        return Response(serializer.errors, status=400)
    except Article.DoesNotExist:
        return Response(status=404)


@api_view(['DELETE'])
def delete_article(request, pk):
    try:
        article = Article.objects.get(id=pk)
        article.delete()
        return Response("Article has been successfully deleted!", status=200)
    except Article.DoesNotExist:
        return Response(status=404)