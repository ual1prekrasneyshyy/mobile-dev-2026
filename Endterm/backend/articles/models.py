from django.db import models

class Article(models.Model):
    title = models.CharField(max_length = 60, unique=True, null=False)
    content = models.TextField(null=False)
    author = models.CharField(max_length=50, null=False)
    views = models.IntegerField(default=0, null=False)