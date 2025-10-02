import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { environment } from "src/environments/environment";

@Injectable({
  providedIn: 'root'
})
export class QuizService {

  constructor(private http: HttpClient) { }

  public createNewQuiz(data: any) {
    return this.http.post(environment.LEARNIX_API + `/quizzes`, data);
  }

  public getAllQuizzes() {
    return this.http.get(environment.LEARNIX_API + `/quizzes`);
  }

  public getQuizByID(id: string) {
    return this.http.get(environment.LEARNIX_API + `/quizzes/` + id);
  }
}
