import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { IonButtons, IonButton, IonContent, IonHeader, IonTitle, IonToolbar, IonIcon, IonFab, IonFabButton, IonList, IonItem, IonLabel, IonListHeader } from '@ionic/angular/standalone';
import { ActivatedRoute, Router } from '@angular/router';
import { QuizService } from "src/services/quiz.service";
import { addIcons } from 'ionicons';
import { chevronBackOutline, add } from 'ionicons/icons';

@Component({
  selector: 'app-details',
  templateUrl: './details.page.html',
  styleUrls: ['./details.page.scss'],
  standalone: true,
  imports: [IonButtons, IonButton, IonContent, IonHeader, IonTitle, IonToolbar, CommonModule, FormsModule, IonIcon, IonFab, IonFabButton, IonList, IonItem, IonLabel, IonListHeader]
})
export class DetailsPage implements OnInit {

  quizId!: string;
  quizName: string = "";
  questions: any = [];

  constructor(private router: Router, private route: ActivatedRoute, private quizService: QuizService) {
    addIcons({ chevronBackOutline, add });
  }


  ngOnInit(): void {
    this.quizId = this.route.snapshot.paramMap.get('id')!;
    this.loadData()
  }

  loadData() {
    this.quizService.getQuizByID(this.quizId).subscribe((data: any) => {
      console.log(data);
      this.quizName = data.quiz
      this.questions = data.questions
    })
  }


  openModal() {

  }

  backButton() {
    this.router.navigate(['/tabs/quiz']);
  }
}
