import { Component, OnInit } from '@angular/core';
import { FormControl, FormGroup, FormsModule, ReactiveFormsModule, Validators } from '@angular/forms';
import { QuizService } from "src/services/quiz.service";
import {
  IonButton,
  IonButtons,
  IonContent,
  IonHeader,
  IonItem,
  IonTitle,
  IonToolbar,
  ModalController,
  IonFooter,
  IonList,
  IonInput,
  IonTextarea
} from '@ionic/angular/standalone';


@Component({
  selector: 'app-project-modal',
  templateUrl: './project-modal.component.html',
  styleUrls: ['./project-modal.component.scss'],
  imports: [FormsModule, ReactiveFormsModule, IonButton, IonButtons, IonContent, IonHeader, IonItem, IonTitle, IonToolbar, IonFooter, IonList, IonInput, IonTextarea],
})
export class ProjectModalComponent implements OnInit {

  public form: FormGroup = new FormGroup({
    quiz: new FormControl("", Validators.required),
    description: new FormControl("")
  });

  constructor(private modalCtrl: ModalController, private quizService: QuizService) { }

  ngOnInit(): void {
    // throw new Error('Method not implemented.');
  }

  cancel() {
    return this.modalCtrl.dismiss(null, 'cancel');
  }

  confirm() {

    if (this.form.valid) {

      this.quizService.createNewQuiz(this.form.value).subscribe((data: any) => {
        this.modalCtrl.dismiss(data, 'confirm')
      })
    } else {
      this.form.markAllAsTouched();
    }
    // return this.modalCtrl.dismiss("", 'confirm');
  }
}
